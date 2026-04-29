import org.junit.After;
import org.junit.Before;

import static io.restassured.RestAssured.baseURI;
import static org.apache.http.HttpStatus.SC_ACCEPTED;

public class BaseTest {

    protected User user;
    protected String accessToken;
    protected CreateUserApi createUserApi;
    protected DeleteUserApi deleteUserApi;

    @Before
    public void start() {
        baseURI = "https://stellarburgers.education-services.ru";
        user = UserGenerator.getRandomUser();
        createUserApi = new CreateUserApi();
        deleteUserApi = new DeleteUserApi();
    }
    @After
    public void deleteUser() {
        if (accessToken != null) {
            deleteUserApi.deleteUser(accessToken)
                    .then()
                    .statusCode(SC_ACCEPTED);
        }
    }
}