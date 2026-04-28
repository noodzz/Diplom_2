import io.qameta.allure.junit4.DisplayName;
import org.junit.After;
import org.junit.Test;

import static org.hamcrest.CoreMatchers.equalTo;

public class CreateDuplicateUserTest extends BaseTest {

    @Test
    @DisplayName("Нельзя создать двух одинаковых пользователей")
    public void cannotCreateDuplicateUser() {
        accessToken = createUserApi.createUser(user)
                .then()
                .statusCode(200)
                .body("success", equalTo(true))
                .extract()
                .path("accessToken");
        createUserApi.createUser(user)
                .then()
                .statusCode(403)
                .body("success", equalTo(false))
                .body("message", equalTo("User already exists"));
    }
}
