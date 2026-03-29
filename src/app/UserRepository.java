package app;

import java.util.*;

public class UserRepository {
    private List<User> users = new ArrayList<>();

    public UserRepository() {

        users.add(new User(1, "John", "john@gmail.com"));
        users.add(new User(2, "Robert", "robert@gmail.com"));
        users.add(new User(3, "Alex", "alex@gmail.com"));
    }

    public Optional<User> findUserById(int id) {
        return users.stream()
                .filter(user -> user.getId() == id)
                .findFirst();
    }

    public Optional<User> findUserByEmail(String email) {
        return users.stream()
                .filter(user -> user.getEmail().equalsIgnoreCase(email))
                .findFirst();
    }

    public Optional<List<User>> findAllUsers() {
        return users.isEmpty() ? Optional.empty() : Optional.of(users);
    }
}
