package ru.vk.education.job;

import java.util.*;

public class Main {
    private static final UserRepository userRepo = new UserRepository();
    private static final JobRepository jobRepo = new JobRepository();

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        while (scanner.hasNextLine()) {
            String line = scanner.nextLine().trim();
            if(line.isEmpty()) {
                continue;
            }
            if(line.equals("exit")) {
                System.exit(0);
            }
            processCommand(line);
        }
    }

    private static void processCommand(String line) {
        String[] parts = line.split("\\s+");
        String command = parts[0];
        switch (command) {
            case "user":
                if (parts.length < 2) {
                    return;
                }
                String userName = parts[1];
                Map<String, String> params = parseParams(Arrays.copyOfRange(parts, 2, parts.length));

                String skillsStr = params.get("skills");
                String expStr = params.get("exp");
                if(skillsStr == null || expStr == null) {
                    return;
                }

                Set<String> skills = new TreeSet<>(Arrays.asList(skillsStr.split(",")));
                int exp = Integer.parseInt(expStr);
                userRepo.addUser(new User(userName, skills, exp));
                break;
            case "job":
                if(parts.length < 2){
                    return;
                }
                String jobTitle = parts[1];
                Map<String, String> jobParams = parseParams(Arrays.copyOfRange(parts, 2 ,parts.length));
                String company = jobParams.get("company");
                String tagsStr = jobParams.get("tags");
                String jobExpStr = jobParams.get("exp");
                if(company == null || tagsStr == null || jobExpStr == null) {
                    return;
                }
                Set<String> tags = new HashSet<>(Arrays.asList(tagsStr.split(",")));
                int jobExp = Integer.parseInt(jobExpStr);
                jobRepo.addJob(new Job(jobTitle, company, tags, jobExp));
                break;
            case "user-list":
                for (User user : userRepo.getAllUsers()) {
                    System.out.println(user.toUserListString());
                }
                break;
            case "job-list":
                for (Job job : jobRepo.getAllJobs()) {
                    System.out.println(job.toJobListString());
                }
                break;
            case "suggest":
                if(parts.length < 2) {
                    return;
                }
                String suggestUser = parts[1];
                User user = userRepo.getUser(suggestUser);
                if(user == null) {
                    return;
                }
                List<Job> allJobs = jobRepo.getAllJobs();
                List<Job> bestJobs = user.findBestJobs(allJobs);
                for (Job job : bestJobs) {
                    System.out.println(job.toJobListString());
                }
                break;
            default:
        }
    }

    private static Map<String, String> parseParams(String[] tokens) {
        Map<String, String> map = new HashMap<>();
        for(String token : tokens) {
            if(token.startsWith("--")) {
                String[] kv = token.substring(2).split("=", 2);
                if(kv.length == 2) {
                    map.put(kv[0], kv[1]);
                }
            }
        }
        return map;
    }
}