package ru.vk.education.job;

import java.util.*;

public class User {
    private final String name;
    private final Set<String> skills;
    private final int experience;

    public User (String name, Collection<String> skills, int experience) {
        this.name = name;
        this.skills = new TreeSet<>(skills);
        this.experience = experience;
    }
    public String toUserListString() {
        return name + " " + String.join(",", skills) + " " + experience;
    }

    public List<Job> findBestJobs(List<Job> jobs) {
        List<JobScore> scored = new ArrayList<>();
        for (Job job : jobs) {
            int score = calculateMatchScore(job);
            if(score > 0) {
                scored.add(new JobScore(job, score));
            }
        }

        scored.sort((js1, js2) -> Integer.compare(js2.score, js1.score));
        List<Job> result = new ArrayList<>();
        for (int i = 0; i < Math.min(2, scored.size()); i++) {
            result.add(scored.get(i).job);
        }
        return result;
    }

    private int calculateMatchScore(Job job) {
        int matches = job.countMatchingTags(skills);
        if(!job.isExperienceSufficient(experience)) {
            matches /= 2;
        }
        return matches;
    }

}
