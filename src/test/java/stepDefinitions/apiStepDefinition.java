package stepDefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.restassured.response.Response;
import static io.restassured.RestAssured.given;
import static org.testng.Assert.assertEquals;

public class apiStepDefinition {
    private Response response;
    // 接口基础URL（根据实际项目替换）
    private static final String BASE_URL = "https://jsonplaceholder.typicode.com"; // 例如：https://reqres.in/api

    @Given("I send a GET request to {string}")
    public void sendGetRequestToEndpoint(String endpoint) {
        // 发送GET请求并保存响应
        response = given()
                .baseUri(BASE_URL)
                .when()
                .get(endpoint)
                .then()
                .extract().response();
    }

    @Then("the status code should be {int}")
    public void verifyStatusCode(int statusCode) {
        // 验证响应状态码
        assertEquals(statusCode, response.getStatusCode());
    }

    @Then("the response should contain {string} and {string}")
    public void verifyResponseContainsKeys(String key1, String key2) {
        // 验证响应体包含指定的JSON字段
        String responseBody = response.getBody().asString();
        assert(responseBody.contains(key1));
        assert(responseBody.contains(key2));
    }
}
