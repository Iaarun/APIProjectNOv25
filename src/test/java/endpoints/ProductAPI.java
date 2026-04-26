package endpoints;

import io.restassured.response.Response;
import utils.LoggerUtil;

import java.util.logging.Logger;

import static io.restassured.RestAssured.given;

public class ProductAPI {

    private static final Logger log = LoggerUtil.getLogger(ProductAPI.class);

    public static Response getSingleProduct(int id){
        log.info("Fetching product with ID: " + id);
        Response response = given().log().all()
                .when().get("/products/" + id).then().log().all().extract().response();

        log.info("Received response with status code: " + response.getStatusCode());
        return response;
    }

    public static Response getAllProducts(){
        log.info("Fetching all products");
        Response response = given().log().all()
                .when().get("/products").then().log().all().extract().response();
        log.info("Received response with status code: " + response.getStatusCode());
        return response;
    }

    public static Response createProduct(Object payload){
        log.info("Creating a new product with payload: " + payload.toString());
        Response response = given()
                .header("Content-Type", "application/json")
                .body(payload)
                .when().post("/products").then().log().all().extract().response();

        log.info("Created product with status code: " + response.getStatusCode());
        return response;
    }

    public static Response updateProduct(Object payload, int id){
        return given()
                .header("Content-Type", "application/json")
                .body(payload)
                .when().put("/products/" + id).then().log().all().extract().response();
    }

    public static Response deleteProduct(int id){
        return given()
                .when().delete("/products/" + id).then().log().all().extract().response();
    }
}