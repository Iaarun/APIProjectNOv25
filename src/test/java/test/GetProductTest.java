package test;

import base.BaseTest;
import endpoints.ProductAPI;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

public class GetProductTest extends BaseTest {

    @Test
    public void validateSingleProduct(){
       Response response=  ProductAPI.getSingleProduct(1);
        Assert.assertEquals(response.getStatusCode(),200);
        Assert.assertEquals(response.jsonPath().get("category").toString(),"men's clothing");

    }

    @Test
    public void validateAllProducts(){
        Response response=  ProductAPI.getAllProducts();
        Assert.assertEquals(response.getStatusCode(),200);
    //    Assert.assertTrue(response.jsonPath().getList("$").size()>0);

    }
}
