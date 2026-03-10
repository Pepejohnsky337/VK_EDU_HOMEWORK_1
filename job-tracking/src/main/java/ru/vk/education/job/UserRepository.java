package ru.vk.education.job;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;

public class UserRepository {
    private final Map<String, User> users = new LinkedHashMap<>(); //

    public void addUser(User user) {
        String name = user.toUserListString().split(" ")[0];
        users.putIfAbsent(name, user);
    }

    public User getUser(String name) {
        return users.get(name);
    }

    public Collection<User> getAllUsers() {
        return users.values();
    }
}
