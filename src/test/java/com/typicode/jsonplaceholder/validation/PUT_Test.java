package com.typicode.jsonplaceholder.validation;

import com.typicode.jsonplaceholder.base.BaseTest;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class PUT_Test extends BaseTest {

    @Test(description = "Send PUT request to post")
    public void sendPutRequestToPost() {
        String requestBody = """
            {
            "userId": 1,
            "id": 1,
            "title": "This title has been updated",
            "body": "This body content has changed as well."
            }
            """;

        given()
                .header("Content-Type", "application/json")
                .body(requestBody)
        .when()
                .put("/posts/1")
        .then()
                .statusCode(200)
                .body("title",equalTo("This title has been updated"))
                .body("body",equalTo("This body content has changed as well."));
    }
}