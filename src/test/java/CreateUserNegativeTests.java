import io.qameta.allure.junit4.DisplayName;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;

import java.util.UUID;

import static org.apache.http.HttpStatus.SC_FORBIDDEN;
import static org.hamcrest.CoreMatchers.equalTo;

@RunWith(Parameterized.class)
public class CreateUserNegativeTests extends BaseTest {
    private final String email;
    private final String password;
    private final String name;

    public CreateUserNegativeTests(String email, String password, String name) {
        this.email = email;
        this.password = password;
        this.name = name;
    }

    @Parameterized.Parameters(name = "email={0}, password={1}, name={2}")
    public static Object[][] data() {
        return new Object[][]{
                {null, "1234", "Миньон"},
                {"minion" + UUID.randomUUID() + "@yandex.ru", null, "Миньон"},
                {"minion" + UUID.randomUUID() + "@yandex.ru", "1234", null}
        };
    }

    @Before
    public void setUp() {
        user = new User();
        if (email != null) user.setEmail(email);
        if (password != null) user.setPassword(password);
        if (name != null) user.setName(name);
    }

    @Test
    @DisplayName("Ошибка при отсутствии обязательных полей")
    public void createUserWithoutRequiredFields() {
        createUserApi.createUser(user)
                .then()
                .statusCode(SC_FORBIDDEN)
                .body("success", equalTo(false))
                .body("message", equalTo("Email, password and name are required fields"));
    }
}
