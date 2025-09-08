package tests;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;
import io.qameta.allure.Allure;


public class ChargesTest {

    @Test(description = "Verify speaker charges API without config file")
    public void testGetCharges() {
        // 🔹 Direct values (no config.properties)
        String baseUrl = "https://freshbot.bharatpe.co.in/nugget";
        String chatId = "4910edec-6161-46c7-aebf-067e30ab44cc";

        Response response = RestAssured
                .given()
                .header("chat_id", chatId)
                .contentType(ContentType.JSON)
                .when()
                .get(baseUrl + "/speaker/charges")
                .then()
                .statusCode(200)
                .extract().response();

        // Attach full JSON to Allure report
        Allure.addAttachment("API Response", "application/json", response.asPrettyString());

        // ✅ Basic validations
        Assert.assertTrue(response.jsonPath().getBoolean("success"));
        Assert.assertEquals(response.jsonPath().getInt("response_code"), 200);
        Assert.assertEquals(response.jsonPath().getString("message"), "OK");

        // ✅ Data validations
        Assert.assertNotNull(response.jsonPath().getList("data.soundBoxChargeDtoList"));
        Assert.assertTrue(response.jsonPath().getList("data.soundBoxChargeDtoList").size() > 0);

        String firstDescription = response.jsonPath().getString("data.soundBoxChargeDtoList[0].description");
        Double firstAmount = response.jsonPath().getDouble("data.soundBoxChargeDtoList[0].deductionAmount");

        Assert.assertEquals(firstDescription, "MONTHLY_RENT");
        Assert.assertTrue(firstAmount > 0.0, "Deduction amount should be greater than 0");
    }
}
