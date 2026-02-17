package com.typicode.jsonplaceholder.validation;

import com.typicode.jsonplaceholder.base.BaseTest;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class PATCH_Test extends BaseTest {

    @Test(description = "Send a PATCH request")
    public void patchRequest() {
        String requestBody = """
                {
                "title": "This title has been patched"
                }
                """;

        given()
                .header("Content-Type", "application/json")
                .body(requestBody)
        .when()
                .patch("/posts/1")
        .then()
                .statusCode(200)
                .body("title",equalTo("This title has been patched"));
    }
}