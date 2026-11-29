package tests;

import base.BaseTest;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;
import payload.UserPayLoad;
import utils.RequestBuilder;

public class UserTest extends BaseTest {

    @Test
    public void createUser() {

        RequestBuilder.getRequest()
                .body(UserPayLoad.createUserPayload())
                .when()
                .post("/users")   // 🔥 no full URL now
                .then()
                .statusCode(201);
    }

    @Test
    public void updateUser() {

        String payload = "{ \"name\": \"Gokul Updated\", \"job\": \"Senior Tester\" }";

        RequestBuilder.getRequest()
                .body(payload)
                .when()
                .put("/users/1")
                .then()
                .statusCode(200)
                .body("name", equalTo("Gokul Updated"));
    }


    @Test
    public void deleteUser() {

        RequestBuilder.getRequest()
                .when()
                .delete("/users/1")
                .then()
                .statusCode(200);
    }
}