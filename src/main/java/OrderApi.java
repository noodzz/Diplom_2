import io.qameta.allure.Step;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class OrderApi {
    @Step("Делаем заказ с токеном")
    public Response makeOrder(Order order, String token) {
        return given()
                .header("Authorization", token)
                .header("Content-type", "application/json")
                .body(order)
                .when()
                .post("/api/orders");
    }

    @Step("Делаем заказ без токена")
    public Response makeOrder(Order order) {
        return given()
                .header("Content-type", "application/json")
                .body(order)
                .when()
                .post("/api/orders");
    }
}
