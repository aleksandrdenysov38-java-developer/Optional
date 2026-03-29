package app;



import java.util.*;

public class Main {
    public static void main(String[] args) {
        UserRepository repo = new UserRepository();


        Optional<User> userById = repo.findUserById(1);
        if (userById.isPresent()) {
            System.out.println("Find: " + userById.get());
        } else {
            System.out.println("User is not found");
        }


        Optional<User> userByEmail = repo.findUserByEmail("robert@gmail.com");
        userByEmail.ifPresentOrElse(
                user -> System.out.println("Find: " + user),
                () -> System.out.println("User is not found")
        );


        Optional<List<User>> allUsers = repo.findAllUsers();
        if (allUsers.isPresent()) {
            System.out.println("Quantity of users: " + allUsers.get().size());
        } else {
            System.out.println("List is empty");
        }
    }
}
