package com.mycompany.GymApp.Utils;

import java.util.Collection;
import java.util.Set;
import java.util.stream.Collectors;

import com.mycompany.GymApp.model.users.User;

public class UserNameGenerator {

    public static String generate(String firstName, String lastName) {
        return firstName + "." + lastName;

    }

    public static String generateUnique(String firstName, String lastName,
            Collection<? extends User> existingUsers) {
        Set<String> existingUsernames = existingUsers.stream()
                .map(User::getUsername)
                .collect(Collectors.toSet());

        String base = generate(firstName, lastName);
        if (!existingUsernames.contains(base)) {
            return base;
        }
        int serial = 1;
        while (existingUsernames.contains(base + serial)) {
            serial++;
        }
        return base + serial;
    }
}
