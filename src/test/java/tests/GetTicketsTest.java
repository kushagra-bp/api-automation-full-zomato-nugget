package tests;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

public class GetTicketsTest {

    @Test
    public void testGetTickets() {
        String baseUrl = "https://freshbot.bharatpe.co.in/nugget/get-tickets";
        String chatId = "99b27e67-8b50-47d9-93b9-4c004ec51e79";

        Response response = RestAssured
                .given()
                .header("chat_id", chatId)
                .when()
                .get(baseUrl)
                .then()
                .statusCode(200)
                .extract().response();

        // Validate top-level fields
        Assert.assertTrue(response.jsonPath().getBoolean("success"));
        Assert.assertEquals(response.jsonPath().getInt("response_code"), 200);

        // Validate at least one ticket exists
        Assert.assertTrue(response.jsonPath().getList("data").size() > 0);

        // Validate fields inside first ticket
        Assert.assertNotNull(response.jsonPath().getString("data[0].ticket_id"));
        Assert.assertEquals(response.jsonPath().getString("data[0].status"), "REOPEN");
    }
}
