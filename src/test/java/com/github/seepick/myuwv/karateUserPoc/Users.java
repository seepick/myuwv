package com.github.seepick.myuwv.karateUserPoc;

import lombok.val;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class Users {

    private static final List<User> users = CsvReader.readUsersFromCsv();

    public static UserSearch find() {
        return new UserSearch();
    }

    public static class UserSearch {
        private Office office = null;
        private Role role = null;

        public UserSearch withOffice(String officeLabel) {
            val found = Arrays.stream(Office.values()).filter(o -> o.name().equalsIgnoreCase(officeLabel)).findFirst();
            if (found.isEmpty()) {
                throw new IllegalArgumentException("Couldn't find office: [" + officeLabel + "]");
            }
            office = found.get();
            return this;
        }

        public UserSearch withRole(String roleLabel) {
            val found = Arrays.stream(Role.values()).filter(o -> o.name().equalsIgnoreCase(roleLabel)).findFirst();
            if (found.isEmpty()) {
                throw new IllegalArgumentException("Couldn't find role: [" + roleLabel + "]");
            }
            role = found.get();
            return this;
        }

        public UserSearch withOtherOfficeThan(User user) {
            office = Arrays.stream(Office.values()).filter(o -> o != user.office()).findFirst().get();
            return this;
        }

        public User get() {
            Stream<User> stream = users.stream();
            if (office != null) {
                stream = stream.filter(p -> p.office() == office);
            }
            if (role != null) {
                stream = stream.filter(p -> p.roles().contains(role));
            }
            val found = stream.findFirst(); // TODO better random user, to not rely on incidental (non-specified) specifics
            if (found.isEmpty()) {
                throw new IllegalArgumentException("Couldn't find any user with given criteria: " + office + " / " + role);
            }
            return found.get();
        }
    }
}
