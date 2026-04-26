public class UserGenerator {
    public static User getRandomUser() {
        String email = "minion" + System.currentTimeMillis() + "@yandex.ru";
        String password = "1234";
        String name = "Миньон";

        return new User(email, password, name);
    }
}
