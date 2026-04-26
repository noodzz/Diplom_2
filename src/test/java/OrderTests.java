import io.qameta.allure.junit4.DisplayName;
import io.restassured.response.Response;
import org.junit.Before;
import org.junit.Test;

import java.util.List;
import java.util.Map;

import static org.hamcrest.CoreMatchers.equalTo;
import static org.hamcrest.CoreMatchers.notNullValue;

public class OrderTests extends BaseTest {
    private Order order;
    private LoginApi loginApi;
    private OrderApi orderApi;
    private IngredientsApi ingredientsApi;

    @Before
    public void setUp() {
        loginApi = new LoginApi();
        orderApi = new OrderApi();
        ingredientsApi = new IngredientsApi();
    }

    @Test
    @DisplayName("Оформление заказа с авторизацией и ингредиентами")
    public void orderFromAuthorizedUser() {
        createUserApi.createUser(user);
        Response loginResponse = loginApi.login(user);
        String token = loginResponse
                .then()
                .extract()
                .path("accessToken");

        Response response = ingredientsApi.getIngredients();

        List<Map<String, Object>> data =
                response.then().extract().path("data");

        String id1 = (String) data.get(0).get("_id");
        String id2 = (String) data.get(1).get("_id");

        order = new Order(List.of(id1, id2));
        orderApi.makeOrder(order, token)
                .then()
                .statusCode(200)
                .body("success", equalTo(true))
                .body("name", notNullValue())
                .body("order.number", notNullValue());
    }

    @Test
    @DisplayName("Оформление заказа без авторизации")
    public void orderFromUnauthorizedUser() {
        Response response = ingredientsApi.getIngredients();

        List<Map<String, Object>> data = response.then().extract().path("data");

        String id1 = (String) data.get(0).get("_id");
        String id2 = (String) data.get(1).get("_id");

        order = new Order(List.of(id1, id2));
        orderApi.makeOrder(order)
                .then()
                .body("success", equalTo(false));
    }

    @Test
    @DisplayName("Оформление заказа с авторизацией без ингредиентов")
    public void orderWithoutIngredients() {
        createUserApi.createUser(user);
        Response loginResponse = loginApi.login(user);
        String token = loginResponse
                .then()
                .extract()
                .path("accessToken");
        order = new Order(List.of());
        orderApi.makeOrder(order, token)
                .then()
                .statusCode(400)
                .body("success", equalTo(false))
                .body("message", equalTo("Ingredient ids must be provided"));
    }

    @Test
    @DisplayName("Оформление заказа с неверным хэшем ингредиентов")
    public void orderWithInvalidIngredient() {
        createUserApi.createUser(user);
        Response loginResponse = loginApi.login(user);
        String token = loginResponse
                .then()
                .extract()
                .path("accessToken");
        order = new Order(List.of("cat", "hello"));
        orderApi.makeOrder(order, token)
                .then()
                .statusCode(500);
    }
}
