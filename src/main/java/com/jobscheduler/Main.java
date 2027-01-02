package com.jobscheduler;

import com.jobscheduler.controller.JobController;
import com.jobscheduler.dto.CreateJobRequest;
import com.jobscheduler.dto.JobResponse;
import com.jobscheduler.model.JobType;
import com.jobscheduler.repository.JobRepository;
import com.jobscheduler.service.JobService;
import java.time.LocalDateTime;

public class Main {
    public static void main(String[] args) {
        JobController controller =
                new JobController(new JobService(new JobRepository()));

        controller.createJob(new CreateJobRequest(
                JobType.REMINDER, "Call Rahul",
                LocalDateTime.now().plusHours(4)));

        controller.createJob(new CreateJobRequest(
                JobType.EMAIL, "Send report to Priya",
                LocalDateTime.now().plusHours(5)));

        for (JobResponse job : controller.getJobs()) {
            System.out.println(job);
        }
    }
}