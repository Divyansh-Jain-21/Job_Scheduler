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

        JobResponse created = controller.createJob(new CreateJobRequest(
                JobType.REMINDER, "Call Rahul",
                LocalDateTime.now().plusHours(4)));

        System.out.println(created);
        System.out.println(controller.getJob(created.id()));
    }
}