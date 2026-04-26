package test;

import base.BaseTest;
import endpoints.ProductAPI;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;
import pojo.Product;
import pojo.Rating;

public class CreateProduct extends BaseTest {

    @Test
    public void createProductTest(){
       // Product product = new Product(0,"Test Product", 19.99, "This is a test product", "electronics", "https://example.com/product-image.jpg", null);

        Rating rating = new Rating();
        rating.setRate(4.5);
        rating.setCount(100);

        Product product = new Product();
        product.setTitle("Test Product");
        product.setPrice(19.99);
        product.setDescription("This is a test product");
        product.setCategory("electronics");
        product.setImage("https://example.com/product-image.jpg");
        product.setRating(rating);

     Response response=  ProductAPI.createProduct(product);
        Assert.assertEquals(response.getStatusCode(), 201);
         Assert.assertEquals(response.jsonPath().get("title").toString(), "Test Product");

    }

    @Test
    public void duplicateIdcreateProductTest(){
        // Product product = new Product(0,"Test Product", 19.99, "This is a test product", "electronics", "https://example.com/product-image.jpg", null);

        Rating rating = new Rating();
        rating.setRate(4.5);
        rating.setCount(100);

        Product product = new Product();
        product.setId(1);
        product.setTitle("Test Product");
        product.setPrice(19.99);
        product.setDescription("This is a test product");
        product.setCategory("electronics");
        product.setImage("https://example.com/product-image.jpg");
        product.setRating(rating);

        Response response=  ProductAPI.createProduct(product);
        Assert.assertEquals(response.getStatusCode(), 500);


    }
}
