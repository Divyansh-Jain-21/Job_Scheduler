package com.jobscheduler.dto;

import com.jobscheduler.model.JobStatus;

public record JobResponse(int id, JobStatus status, int tries) {}