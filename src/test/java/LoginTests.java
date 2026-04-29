import io.qameta.allure.junit4.DisplayName;
import org.junit.Before;
import org.junit.Test;

import static org.apache.http.HttpStatus.SC_OK;
import static org.apache.http.HttpStatus.SC_UNAUTHORIZED;
import static org.hamcrest.CoreMatchers.equalTo;
import static org.hamcrest.CoreMatchers.notNullValue;

public class LoginTests extends BaseTest {
    private LoginApi loginApi;

    @Before
    public void setUp() {
        loginApi = new LoginApi();
        accessToken = createUserApi.createUser(user)
                .then()
                .extract()
                .path("accessToken");
    }

    @Test
    @DisplayName("Успешная авторизация")
    public void loginSuccess() {
        loginApi.login(user)
                .then()
                .statusCode(SC_OK)
                .body("success", equalTo(true))
                .body("accessToken", notNullValue())
                .body("refreshToken", notNullValue())
                .body("user.email", equalTo(user.getEmail()))
                .body("user.name", equalTo(user.getName()));
    }

    @Test
    @DisplayName("Ошибка при неверном логине")
    public void loginWrongEmail() {
        User wrongEmailUser = new User("wrong@yandex.ru", user.getPassword(), user.getName());

        loginApi.login(wrongEmailUser)
                .then()
                .statusCode(SC_UNAUTHORIZED)
                .body("success", equalTo(false))
                .body("message", equalTo("email or password are incorrect"));
    }

    @Test
    @DisplayName("Ошибка при неверном пароле")
    public void loginWrongPassword() {
        User wrongPasswordUser = new User(user.getEmail(), "wrongPassword", user.getName());

        loginApi.login(wrongPasswordUser)
                .then()
                .statusCode(SC_UNAUTHORIZED)
                .body("success", equalTo(false))
                .body("message", equalTo("email or password are incorrect"));
    }
}
