import io.qameta.allure.junit4.DisplayName;
import org.junit.Test;

import static org.apache.http.HttpStatus.SC_FORBIDDEN;
import static org.apache.http.HttpStatus.SC_OK;
import static org.hamcrest.CoreMatchers.equalTo;

public class CreateDuplicateUserTest extends BaseTest {

    @Test
    @DisplayName("Нельзя создать двух одинаковых пользователей")
    public void cannotCreateDuplicateUser() {
        accessToken = createUserApi.createUser(user)
                .then()
                .statusCode(SC_OK)
                .body("success", equalTo(true))
                .extract()
                .path("accessToken");
        createUserApi.createUser(user)
                .then()
                .statusCode(SC_FORBIDDEN)
                .body("success", equalTo(false))
                .body("message", equalTo("User already exists"));
    }
}
