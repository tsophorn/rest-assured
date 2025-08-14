package com.example.restassured_test;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.boot.test.context.SpringBootTest;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class UserControllerTest {

    @LocalServerPort
    private int port;

// Setup Method
    @BeforeEach
    public void setup() {
        RestAssured.baseURI = "http://localhost";
        RestAssured.port = port;
    }
    @Test
    public void testGetUser() {
        given().
                when().
                get("/users/1").
                then().
                statusCode(200).
                contentType(ContentType.JSON).
                body("id", equalTo(1)).
                body("name", equalTo("John Doe")).
                body("email", equalTo("john@example.com"));
    }

    @Test
    public void testGetUserNotFound() {
        given().
                when().
                get("/users/100").
                then().
                statusCode(404);
    }

    @Test
    public void testCreateUser() {
        String requestBody = """
            {
                "name": "Jane Doe",
                "email": "jane@example.com"
            }
            """;

        given().
                contentType(ContentType.JSON).
                body(requestBody).
                when().
                post("/users").
                then().
                statusCode(201).
                contentType(ContentType.JSON).
                body("id", greaterThan(0)).
                body("name", equalTo("Jane Doe")).
                body("email", equalTo("jane@example.com"));
    }

}