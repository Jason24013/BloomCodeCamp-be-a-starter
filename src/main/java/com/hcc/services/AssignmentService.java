package com.hcc.services;

import com.hcc.entities.Assignment;
import com.hcc.entities.User;
import com.hcc.enums.AssignmentStatusEnum;
import com.hcc.repositories.AssignmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AssignmentService {
    @Autowired
    private AssignmentRepository assignmentRepository;

    public List<Assignment> findByUser(User user) {
        // Carlos (Reviewer) needs to see different things than Bob (Learner)
        boolean isReviewer = user.getAuthorities().stream()
                .anyMatch(auth -> auth.getAuthority().equals("ROLE_REVIEWER"));

        if (isReviewer) {
            return assignmentRepository.findAllByCodeReviewerOrStatus(user, "Submitted");
        }
        return assignmentRepository.findByUser(user);
    }

    public Assignment save(User user) {
        Assignment assignment = new Assignment();
        assignment.setStatus(AssignmentStatusEnum.valueOf("Pending Submission"));
        assignment.setUser(user);
        // Set a default assignment number logic here
        return assignmentRepository.save(assignment);
    }

    public Optional<Assignment> findById(Long id) {
        return assignmentRepository.findById(id);
    }

    public Assignment update(Long id, Assignment updatedAssignment) {
        return assignmentRepository.findById(id)
                .map(existingAssignment -> {
                    existingAssignment.setGithubUrl(updatedAssignment.getGithubUrl());
                    existingAssignment.setBranch(updatedAssignment.getBranch());
                    existingAssignment.setNumber(updatedAssignment.getNumber());
                    existingAssignment.setReviewVideoUrl(updatedAssignment.getReviewVideoUrl());

                    if (updatedAssignment.getStatus() != null) {
                        existingAssignment.setStatus(updatedAssignment.getStatus());
                    }

                    if (updatedAssignment.getCodeReviewer() != null) {
                        existingAssignment.setCodeReviewer(updatedAssignment.getCodeReviewer());
                    }

                    return assignmentRepository.save(existingAssignment);
                })
                .orElseThrow(() -> new RuntimeException("Assignment with id " + id + " not found"));
    }

}