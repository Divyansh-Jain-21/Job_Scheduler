package com.jobscheduler.model;

import java.time.LocalDateTime;

public class Job {
    private final int id;
    private final JobType type;
    private final String message;
    private final LocalDateTime runAt;
    private JobStatus status = JobStatus.PENDING;
    private int tries = 0;

    public Job(int id, JobType type, String message, LocalDateTime runAt) {
        this.id = id;
        this.type = type;
        this.message = message;
        this.runAt = runAt;
    }

    public void start() { status = JobStatus.RUNNING; tries++; }
    public void complete() { status = JobStatus.DONE; }
    public void fail() { status = JobStatus.FAILED; }

    public int getId() { return id; }
    public JobType getType() { return type; }
    public String getMessage() { return message; }
    public LocalDateTime getRunAt() { return runAt; }
    public JobStatus getStatus() { return status; }
    public int getTries() { return tries; }
}