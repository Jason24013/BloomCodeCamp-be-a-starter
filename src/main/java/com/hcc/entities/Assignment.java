package com.hcc.entities;

import com.hcc.enums.AssignmentStatusEnum;

import javax.persistence.*;

@Entity
@Table(name = "\"assignment\"")
public class Assignment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private String title;
    @Column(nullable = false)
    private Integer number;

    @Column(nullable = false)
    private String githubUrl;

    @Column(nullable = false)
    private String branch;

    @Column(nullable = false)
    private String reviewVideoUrl;

    @Enumerated(EnumType.STRING)
    private AssignmentStatusEnum status;

    // 2. IMPORTANT: Update the setter method to accept AssignmentStatusEnum
    public void setStatus(AssignmentStatusEnum status) {
        this.status = status;
    }

    // 3. Update the getter too
    public AssignmentStatusEnum getStatus() {
        return status;
    }

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @ManyToOne
    @JoinColumn(name = "Reviewer_Id", nullable = true)
    private User codeReviewer;

    public Assignment() {}

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public Integer getNumber() {
        return number;
    }

    public void setNumber(Integer number) {
        this.number = number;
    }

    public String getGithubUrl() {
        return githubUrl;
    }

    public void setGithubUrl(String githubUrl) {
        this.githubUrl = githubUrl;
    }

    public String getBranch() {
        return branch;
    }

    public void setBranch(String branch) {
        this.branch = branch;
    }

    public String getReviewVideoUrl() {
        return reviewVideoUrl;
    }

    public void setReviewVideoUrl(String reviewVideoUrl) {
        this.reviewVideoUrl = reviewVideoUrl;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public User getCodeReviewer() {
        return codeReviewer;
    }

    public void setCodeReviewer(User codeReviewer) {
        this.codeReviewer = codeReviewer;
    }
}
