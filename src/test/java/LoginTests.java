import io.qameta.allure.junit4.DisplayName;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import static org.hamcrest.CoreMatchers.equalTo;
import static org.hamcrest.CoreMatchers.notNullValue;

public class LoginTests extends BaseTest {
    private LoginApi loginApi;

    @Before
    public void setUp() {
        loginApi = new LoginApi();
    }

    @Test
    @DisplayName("Успешная авторизация")
    public void loginSuccess() {
        accessToken = createUserApi.createUser(user)
                .then()
                .extract()
                .path("accessToken");

        loginApi.login(user)
                .then()
                .statusCode(200)
                .body("success", equalTo(true))
                .body("accessToken", notNullValue())
                .body("refreshToken", notNullValue())
                .body("user.email", equalTo(user.getEmail()))
                .body("user.name", equalTo(user.getName()));
    }

    @Test
    @DisplayName("Ошибка при неверном логине или пароле")
    public void loginWrongCredentials() {
        User unregisteredUser = UserGenerator.getRandomUser();

        loginApi.login(unregisteredUser)
                .then()
                .statusCode(401)
                .body("success", equalTo(false))
                .body("message", equalTo("email or password are incorrect"));
    }
}
