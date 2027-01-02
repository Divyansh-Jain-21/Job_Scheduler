package com.jobscheduler.controller;

import com.jobscheduler.dto.CreateJobRequest;
import com.jobscheduler.dto.JobResponse;
import com.jobscheduler.service.JobService;

public class JobController {
    private final JobService service;

    public JobController(JobService service) {
        this.service = service;
    }

    public JobResponse createJob(CreateJobRequest request) {
        return service.create(request);
    }

    public JobResponse getJob(int id) {
        return service.get(id);
    }
}