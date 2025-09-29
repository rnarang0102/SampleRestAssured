package api;

import data.DataProviders;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import model.Data;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import utils.RequestUtils;

@Listeners
public class AddUser {

    Response response;
    String responseBody;
    private String productId;
    RequestUtils requestUtils = new RequestUtils();
//    @Test(dataProvider = "userData", dataProviderClass = data.DataProviders.class)
//    public void addUser(String userName, String password)
//    {
//       response= requestUtils.postUser(userName, password);
//       responseBody = response.getBody().asString();
//        System.out.println(responseBody);
//        JsonPath jsonPath = new JsonPath(responseBody);
//        String userId = jsonPath.get("userID");
//        String username = jsonPath.get("username");
////        SoftAssert softAssert= new SoftAssert();
////        softAssert.assertEquals(code, "12");
////        softAssert.assertEquals(message, "User exists!");
////        softAssert.assertAll();
//        System.out.println(userId);
//        System.out.println(userName);
//
//    }
    @Test(priority = 0, dataProvider = "addProduct", dataProviderClass = data.DataProviders.class)
    public void addProduct(String name, Data data)
    {
 response = requestUtils.addObject(name, data);
 responseBody = response.getBody().prettyPrint();
 JsonPath jsonPath = new JsonPath(responseBody);
   productId  = jsonPath.getString("id");



    }
    @Test(priority = -5, dependsOnMethods = "addProduct")
    public void getProduct()
    {
        response = requestUtils.getProduct(productId);
        responseBody = response.getBody().prettyPrint();
        JsonPath jsonPath = new JsonPath(responseBody);
        boolean hasDataKey = jsonPath.get("data") != null;
        System.out.println("Data key present: " + hasDataKey);

    }
    @Test(priority = 0, dependsOnMethods = "addProduct" ,dataProvider = "updateProduct", dataProviderClass = data.DataProviders.class)
    public void updateProduct(String name, Data data)
    {
        response = requestUtils.updateProduct(name,data,productId);
        responseBody = response.getBody().prettyPrint();
    }
    @Test(priority = 2, dependsOnMethods = "addProduct")
    public void deleteProduct()
    {
        response = requestUtils.deleteProduct(productId);
        responseBody = response.getBody().prettyPrint();
    }
    @Test(priority = 1, dependsOnMethods = "addProduct", dataProvider = "patchProduct",dataProviderClass = data.DataProviders.class )
    public void patchProduct(String name)
    {
        response = requestUtils.patchProduct(name, productId);
        responseBody = response.getBody().prettyPrint();
    }




}
