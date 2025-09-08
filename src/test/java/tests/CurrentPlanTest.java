package tests;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;
import utils.ConfigManager;
public class CurrentPlanTest {
    @Test
    public void testCurrentPlan() {
        String baseUrl = ConfigManager.get("baseUrl");
        String chatId = ConfigManager.get("chat_id_current");
        Response response = RestAssured
                .given()
                .header("chat_id", chatId)
                .when()
                .get(baseUrl + "/speaker/current-plan")
                .then()
                .statusCode(200)
                .extract().response();
        response.then().log().all().statusCode(200);
        Assert.assertEquals(response.jsonPath().getString("applicationStatus"), "ACTIVE");
        Assert.assertTrue(response.jsonPath().getDouble("rentalAmount") > 0);
    }
}
