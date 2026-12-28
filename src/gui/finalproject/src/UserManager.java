package gui.finalproject.src;

import java.util.Map;
import java.util.List;
import java.util.stream.Collectors;

public class UserManager {

    private Map<String, User> users;

    public UserManager() {
        this.users = cafe.DB.getUsers(); // Fetch from singleton
    }

    public List<User> searchUsers(String keyword) {
        return users.values().stream()
            .filter(user -> user.getUserName().contains(keyword) || user.getFirstName().contains(keyword) || user.getLastName().contains(keyword))
            .collect(Collectors.toList());
    }

    public List<User> sortUsersByField(String field) {
        return users.values().stream()
            .sorted((u1, u2) -> {
                switch (field.toLowerCase()) {
                    case "username":
                        return u1.getUserName().compareTo(u2.getUserName());
                    case "firstname":
                        return u1.getFirstName().compareTo(u2.getFirstName());
                    case "lastname":
                        return u1.getLastName().compareTo(u2.getLastName());
                    default:
                        throw new IllegalArgumentException("Invalid field for sorting");
                }
            })
            .collect(Collectors.toList());
    }
}
