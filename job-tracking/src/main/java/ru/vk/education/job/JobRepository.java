package ru.vk.education.job;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class JobRepository {
    private final Map<String, Job> jobs = new LinkedHashMap<>();

    public void addJob(Job job) {
        String title = job.toJobListString().split(" at ")[0];
        jobs.putIfAbsent(title, job);
    }

    public Job getJob(String title) {
        return jobs.get(title);
    }

    public List<Job> getAllJobs() {
        return new ArrayList<>(jobs.values());
    }
}
