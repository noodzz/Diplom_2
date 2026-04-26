import io.qameta.allure.Step;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class IngredientsApi {
    @Step("Получаем ингредиенты")
    public Response getIngredients() {
        return given()
                .when()
                .get("/api/ingredients");
    }
}
