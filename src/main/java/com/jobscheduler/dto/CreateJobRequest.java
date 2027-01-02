package com.jobscheduler.dto;

import com.jobscheduler.model.JobType;
import java.time.LocalDateTime;

public record CreateJobRequest(JobType type, String message, LocalDateTime runAt) {}