package com.typicode.jsonplaceholder.validation;

import com.typicode.jsonplaceholder.base.BaseTest;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class POST_Test extends BaseTest {

    @Test(description = "Create a post")
    public void createPost() {
        String requestBody = """
            {
                "userId": 10,
                "id": 1,
                "title": "lorem ipsum",
                "body": "Neque porro quisquam est qui dolorem ipsum quia dolor sit amet, consectetur, adipisci velit"
            }
            """;

        given()
                .header("Content-Type", "application/json")
                .body(requestBody)
        .when()
                .post("/posts")
        .then()
                .statusCode(201)
                .body("userId",equalTo(10))
                .body("id",equalTo(101))
                .body("title",equalTo("lorem ipsum"))
                .body("body",containsString("Neque porro quisquam"));
    }
}
