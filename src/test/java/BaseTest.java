import org.junit.Before;

import static io.restassured.RestAssured.baseURI;

public class BaseTest {

    protected User user;
    protected CreateUserApi createUserApi;

    @Before
    public void start() {
        baseURI = "https://stellarburgers.education-services.ru";
        user = UserGenerator.getRandomUser();
        createUserApi = new CreateUserApi();
    }
}