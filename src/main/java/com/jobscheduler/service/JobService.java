package com.jobscheduler.service;

import com.jobscheduler.dto.CreateJobRequest;
import com.jobscheduler.dto.JobResponse;
import com.jobscheduler.model.Job;
import com.jobscheduler.repository.JobRepository;
import java.util.ArrayList;
import java.util.List;

public class JobService {
    private final JobRepository repository;
    private int nextId = 1;

    public JobService(JobRepository repository) {
        this.repository = repository;
    }

    public JobResponse create(CreateJobRequest request) {
        Job job = new Job(nextId++, request.type(),
                request.message(), request.runAt());
        repository.save(job);
        return toResponse(job);
    }

    public JobResponse get(int id) {
        Job job = repository.findById(id);
        if (job == null) {
            throw new IllegalArgumentException("Job not found: " + id);
        }
        return toResponse(job);
    }

    private JobResponse toResponse(Job job) {
        return new JobResponse(job.getId(), job.getStatus(), job.getTries());
    }

    public List<JobResponse> getAll() {
        List<JobResponse> responses = new ArrayList<>();
        for (Job job : repository.findAll()) {
            responses.add(toResponse(job));
        }
        return responses;
    }
}