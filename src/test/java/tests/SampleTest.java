package tests;

import base.BaseTest;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class SampleTest extends BaseTest {

    @Test
    public void getUsers() {

        given()
                .when()
                .get("/users")
                .then()
                .statusCode(200);
    }
}