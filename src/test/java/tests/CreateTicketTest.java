package tests;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;
import io.qameta.allure.*;


public class CreateTicketTest {

    @Epic("Ticket Management")
    @Feature("Create Ticket API")
    @Story("User creates replacement ticket")
    @Description("Verify that ticket is created successfully and status is escalated to BharatPe Speaker")
    @Test
    public void testCreateTicket() {
        String baseUrl = "https://freshbot.bharatpe.co.in/nugget";  // matches curl
        String chatId = "711559d6-0ce3-421b-9d5b-89aeb8e0fc10";     // from curl

        String payload = "{\n" +
                "  \"subject\": \"Replacement Pickup Delay for BharatPe Speaker\",\n" +
                "  \"description\": \"Customer has raised a replacement request for the BharatPe speaker but the pickup has not been done beyond the expected TAT. Immediate action is required to resolve the pickup delay.\",\n" +
                "  \"priority\": 1,\n" +
                "  \"status\": 32,\n" +
                "  \"custom_fields\": {\n" +
                "    \"cf_t1\": \"BharatPe Speaker\",\n" +
                "    \"cf_t2\": \"Replacement Request\",\n" +
                "    \"cf_type\": \"Complaint\"\n" +
                "  },\n" +
                "  \"type\": \"Replacement Request - Pickup not done beyond TAT\",\n" +
                "  \"groupId\": 81000259042\n" +
                "}";

        Response response = RestAssured
                .given()
                .header("chat_id", chatId)
                .contentType(ContentType.JSON)
                .body(payload)
                .when()
                .post(baseUrl + "/create-ticket")
                .then()
                .statusCode(200)
                .extract().response();

        // Validate response structure
        Assert.assertNotNull(response.jsonPath().get("id"), "Ticket ID should not be null");
        Assert.assertEquals(
                response.jsonPath().getString("status"),
                "ESCALATED_TO_BHARATPE_SPEAKER",
                "Status should match expected"
        );
    }
}
