package app;

import java.util.List;
import java.util.Optional;

public class OptionalDemo {

    public void demonstrateFindById(UserRepository repository, int id) {
        Optional<User> userOpt = repository.findUserById(id);
        if (userOpt.isPresent()) {
            System.out.println("Користувача за id=" + id + " знайдено: " + userOpt.get());
        } else {
            System.out.println("Користувача за id=" + id + " не знайдено.");
        }
    }

    public void demonstrateFindByEmail(UserRepository repository, String email) {
        Optional<User> userOpt = repository.findUserByEmail(email);
        if (userOpt.isPresent()) {
            System.out.println("Користувача за email '" + email + "' знайдено: " + userOpt.get());
        } else {
            System.out.println("Користувача за email '" + email + "' не знайдено.");
        }
    }

    public void demonstrateFindAllUsers(UserRepository repository) {
        Optional<List<User>> allUsersOpt = repository.findAllUsers();
        if (allUsersOpt.isPresent()) {
            List<User> userList = allUsersOpt.get();
            System.out.println("Список користувачів присутній. Кількість користувачів: " + userList.size());
        } else {
            System.out.println("Список користувачів відсутній або порожній.");
        }
    }

    public static void main(String[] args) {
        List<User> initialUsers = List.of(
                new User(1, "Олена Коваленко", "olena.kovalenko@example.com"),
                new User(2, "Максим Бондар", "maksym.bondar@example.com"),
                new User(3, "Ірина Ткаченко", "iryna.tkachenko@example.com")
        );

        UserRepository repository = new UserRepository(initialUsers);
        OptionalDemo demo = new OptionalDemo();

        demo.demonstrateFindById(repository, 2);
        demo.demonstrateFindById(repository, 99);

        demo.demonstrateFindByEmail(repository, "iryna.tkachenko@example.com");
        demo.demonstrateFindByEmail(repository, "missing@example.com");

        demo.demonstrateFindAllUsers(repository);

        UserRepository emptyRepository = new UserRepository(List.of());
        demo.demonstrateFindAllUsers(emptyRepository);
    }
}