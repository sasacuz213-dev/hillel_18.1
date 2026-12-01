package app;
import java.util.List;
public class Main {
    public static void main(String[] args) {
        List<User> users = List.of(
                new User(1, "Олена Коваленко", "olena.kovalenko@example.com"),
                new User(2, "Максим Бондар", "maksym.bondar@example.com")
        );

        UserRepository repository = new UserRepository(users);
        OptionalDemo demo = new OptionalDemo();

        demo.demonstrateFindById(repository, 1);
        demo.demonstrateFindByEmail(repository, "maksym.bondar@example.com");
        demo.demonstrateFindAllUsers(repository);
    }
}