package utils;

import io.restassured.response.Response;
import model.AccountData;
import model.AddObject;
import model.Data;

import java.util.HashMap;

import static io.restassured.RestAssured.given;


public class RequestUtils {

    public Response postUser(String username, String password)
    {
        AccountData accountData = new AccountData();
        accountData.setUserName(username);
        accountData.setPassword(password);
        Response response = given().
                header("accept", "us").
                header("Content-Type", "application/json").
                body(accountData).
                when().post("https://demoqa.com/Account/v1/User").then().
                assertThat().statusCode(201).extract().response();
        return  response;

    }
    public Response addObject(String name, Data data)
    {
        AddObject addObject = new AddObject();
        addObject.setName(name);
        addObject.setData(data);

        Response response = given().
                header("Content-Type", "application/json").
                body(addObject).
                when().post("https://api.restful-api.dev/objects").then().
                assertThat().statusCode(200).extract().response();
        return  response;

    }
    public Response getProduct(String id)
    {
        Response response = given().
                header("Content-Type", "application/json").
                when().get("https://api.restful-api.dev/objects/" +id).then().
                assertThat().statusCode(200).extract().response();
        return  response;

    }
    public Response updateProduct(String name, Data data,String id)
    {  AddObject addObject = new AddObject();
        addObject.setName(name);
        addObject.setData(data);
        Response response = given().
                header("Content-Type", "application/json").
                body(addObject).
                when().put("https://api.restful-api.dev/objects/" +id).then().
                assertThat().statusCode(200).extract().response();
        return  response;

    }
    public Response deleteProduct(String id)
    {
        Response response = given().
                header("Content-Type", "application/json").
                when().delete("https://api.restful-api.dev/objects/" +id).then().
                assertThat().statusCode(200).extract().response();
        return  response;

    }
    public Response patchProduct(String name, String id)
    {  AddObject addObject= new AddObject();
        addObject.setName(name);
        Response response = given().
                header("Content-Type", "application/json").
                body(addObject).
                when().patch("https://api.restful-api.dev/objects/" +id).then().
                assertThat().statusCode(200).extract().response();
        return  response;

    }

}
