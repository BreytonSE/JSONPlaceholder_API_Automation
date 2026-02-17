package com.typicode.jsonplaceholder.validation;

import com.typicode.jsonplaceholder.base.BaseTest;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class GET_Test extends BaseTest {

    @Test(description = "Get all posts")
    public void getAllPosts() {
        given()
        .when()
                .get("/posts")
        .then()
                .statusCode(200)
                .time(lessThan(2000L))
                .body("title",notNullValue());
    }

    @Test(description = "Get post by a specific ID")
    public void getPostById() {
        given()
        .when()
                .get("/posts/3")
        .then()
                .statusCode(200)
                .time(lessThan(2000L))
                .body("userId",equalTo(1))
                .body("id",equalTo(3))
                .body("title",notNullValue());
    }

    @Test(description = "Get post comment by a specific ID")
    public void getPostCommentsById(){
        given()
        .when()
                .get("/posts/3/comments")
        .then()
                .statusCode(200)
                .time(lessThan(2000L))
                .body("body",notNullValue());
    }

    @Test(description = "Get post comment by post id")
    public void getPostCommentByPostId(){
        given()
        .when()
                .get("/comments?postId=3")
        .then()
                .statusCode(200)
                .time(lessThan(2000L))
                .body("postId",notNullValue());
    }
}