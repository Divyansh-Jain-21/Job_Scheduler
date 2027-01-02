package com.jobscheduler.repository;

import com.jobscheduler.model.Job;
import java.util.HashMap;
import java.util.Map;
import java.util.ArrayList;
import java.util.List;

public class JobRepository {
    private final Map<Integer, Job> jobs = new HashMap<>();

    public void save(Job job) { jobs.put(job.getId(), job); }
    public Job findById(int id) { return jobs.get(id); }
    public List<Job> findAll() {
        return new ArrayList<>(jobs.values());
    }
}