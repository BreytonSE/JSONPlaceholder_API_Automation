package com.typicode.jsonplaceholder.validation;

import com.typicode.jsonplaceholder.base.BaseTest;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class DELETE_Test extends BaseTest {

    @Test(description = "Delete posts")
    public void deletePosts() {
        given()
        .when()
                .delete("/posts/4")
        .then()
                .statusCode(anyOf(is(200), is(204)));
    }
}