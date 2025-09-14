package org.example;

import io.restassured.RestAssured;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.equalTo;
import files.Payload;
import io.restassured.path.json.*;
import org.testng.Assert;
public class Basics {
    //String baseURI="https://rahulshettyacademy.com";
    
    public static void main(String[] args) {

        // Valadired if add please aou in working as expected
        // given - all input details
        // when - submit the api
        // then - validate the response 

        //add place -> update place with new address -> get place to validate if new address is presentin response

       //add place 
        RestAssured.baseURI="https://rahulshettyacademy.com";
        
        String response = given().log().all().queryParam("key","qaclick123")
        .header("Content-Type","application/json").body(Payload.addPlace())
        .when().post("/maps/api/place/add/json")
        .then().log().all().assertThat().statusCode(200).body("scope",equalTo("APP"))
        .header("Content-Length", equalTo("194")).extract().response().asString();
        
        System.out.println(response);
        
        JsonPath js = new JsonPath(response);
        String placeId = js.getString("place_id");
        System.out.println(placeId);

        //update place with new address 
        String newAddress = "70, side layout, cohen 09";
        String responseUpdate = given().log().all().queryParam("key","qaclick123")
        .header("Content-Type","application/json")
        .body(Payload.updatePlace(placeId,newAddress))
        .when().put("/maps/api/place/update/json")
        .then().log().all().assertThat().statusCode(200).body("msg",equalTo("Address successfully updated")).extract().response().asString();
        
        System.out.println(responseUpdate);
        
        //get place to validate if new address is presentin response

       String responseGet = given().log().all().queryParam("key","qaclick123")
       .queryParam("place_id",placeId)
       .when().get("/maps/api/place/get/json")
       .then().assertThat().log().all().statusCode(200).extract().response().asString();
     
        JsonPath jsGet = new JsonPath(responseGet);
        String address = jsGet.getString("address");
        System.out.println(address);
        Assert.assertEquals(address, newAddress);

    }
}
