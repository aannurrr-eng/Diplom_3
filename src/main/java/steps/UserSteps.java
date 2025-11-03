package steps;

import io.qameta.allure.Step;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import model.LoginUser;
import model.User;

import java.net.HttpURLConnection;

import static data.EndPoints.*;
import static io.restassured.RestAssured.given;

public class UserSteps {


    @Step("Create user: send post request to " +  CREATE_USER)
    public static void createUser(User user)
    {
        given()
                .contentType(ContentType.JSON)
                .body(user)
                .post(CREATE_USER);
    }

    @Step("Login user: send post request to " +  LOGIN_USER)
    public static Response loginUser(LoginUser lUser)
    {
        return given()
                .contentType(ContentType.JSON)
                .body(lUser)
                .post(LOGIN_USER);
    }

    @Step("Delete user if exists: send post request to " +  DELETE_USER)
    public static void deleteUser(User user)
    {
        LoginUser lUser = new LoginUser(user.getEmail(), user.getPassword());
        Response response = loginUser(lUser);
        if (response.getStatusCode() != HttpURLConnection.HTTP_OK)
            return;
        String token = response
                .path("accessToken");
        given()
                .when()
                .header("Authorization", token)
                .delete(DELETE_USER).then().statusCode(HttpURLConnection.HTTP_ACCEPTED);
    }
}
