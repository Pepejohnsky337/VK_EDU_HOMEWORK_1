package ru.vk.education.job;

import java.util.Collection;
import java.util.HashSet;
import java.util.Set;

public class Job {
    private final String title;
    private final String company;
    private final Set<String> tags;
    private final int requiredExp;

    public Job(String title, String company, Collection<String> tags, int requiredExp) {
        this.title = title;
        this.company = company;
        this.tags = new HashSet<>(tags);
        this.requiredExp = requiredExp;
    }

    public int countMatchingTags(Set<String> skills) {
        int count = 0;
        for (String skill : skills) {
            if (tags.contains(skill)) {
                count++;
            }
        }
        return count;
    }

    public boolean isExperienceSufficient(int userExp) {
        return userExp >= requiredExp;
    }

    public String toJobListString() {
        return title + " at " + company;
    }
}
