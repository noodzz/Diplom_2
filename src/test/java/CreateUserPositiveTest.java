import io.qameta.allure.junit4.DisplayName;
import org.junit.Test;

import static org.apache.http.HttpStatus.SC_OK;
import static org.hamcrest.CoreMatchers.equalTo;

public class CreateUserPositiveTest extends BaseTest {
    @Test
    @DisplayName("Можно создать уникального пользователя")
    public void createUserSuccess() {
        accessToken = createUserApi.createUser(user)
                .then()
                .statusCode(SC_OK)
                .body("success", equalTo(true))
                .extract()
                .path("accessToken");
    }
}
