package tests;

import io.qameta.allure.Allure;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;
import io.qameta.allure.restassured.AllureRestAssured;

public class ReturnChargesTest {

    @Test(description = "Verify speaker return charges API when response body is empty")
    public void testGetReturnCharges() {
        // Direct values (no config file used)
        String baseUrl = "https://freshbot.bharatpe.co.in/nugget";
        String chatId = "99b27e67-8b50-47d9-93b9-4c004ec51e79";

        Response response = RestAssured
                .given()
                .header("chat_id", chatId)
                .contentType(ContentType.JSON)
                .when()
                .get(baseUrl + "/speaker/return-charges")
                .then()
                .statusCode(200) // ✅ ensure API returns 200
                .extract().response();

        String responseBody = response.asString();

        // Attach raw response to Allure
        Allure.addAttachment("API Response", "application/json", responseBody);

        // ✅ Basic validation
        Assert.assertNotNull(responseBody, "Response body is null");

        if (responseBody.trim().isEmpty()) {
            System.out.println("⚠️ API returned 200 but response body is empty.");
            Allure.addAttachment("Notice", "Response body is empty");
        } else {
            System.out.println("✅ Response body received: " + responseBody);
        }
        Response response1 = RestAssured
                .given()
                .filter(new AllureRestAssured())   // <-- adds request/response to report
                .header("chat_id", chatId)
                .contentType(ContentType.JSON)
                .when()
                .get(baseUrl + "/speaker/return-charges")
                .then()
                .statusCode(200)
                .extract().response();

    }
}
