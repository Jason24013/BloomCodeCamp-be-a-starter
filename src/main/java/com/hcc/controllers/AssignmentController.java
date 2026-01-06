package com.hcc.controllers;

import com.hcc.enums.AssignmentStatusEnum;
import com.hcc.repositories.AssignmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/assignments")
@CrossOrigin(origins = "*")
public class AssignmentController {

    @Autowired
    private AssignmentRepository assignmentRepo;

    @GetMapping("")
    public ResponseEntity<?> getAssignments() {
        return ResponseEntity.ok(assignmentRepo.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getAssignment(@PathVariable Long id) {
        return assignmentRepo.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/{id}/submit")
    public ResponseEntity<?> submitAssignment(@PathVariable Long id, @RequestBody Map<String, String> payload) {
        return assignmentRepo.findById(id).map(assignment -> {
            assignment.setGithubUrl(payload.get("githubUrl"));
            assignment.setBranch(payload.get("branch"));

            assignment.setStatus(AssignmentStatusEnum.IN_REVIEW);

            assignmentRepo.save(assignment);
            return ResponseEntity.ok(assignment);
        }).orElse(ResponseEntity.notFound().build());
    }
}