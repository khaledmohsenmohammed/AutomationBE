package org.example;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import files.Payload;
import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;

public class DynamicJson {
    //this method is used to add the book to the library
    @Test(dataProvider="BooksData")
    public void addBook(String name, String isbn, String aisle, String author) {
        RestAssured.baseURI="https://rahulshettyacademy.com";
        String response = given().header("Content-Type","application/json").body(Payload.addBook(name, isbn, aisle, author))
        .when()
        .post("/Library/Addbook.php")
        .then().log().all()
        .assertThat()
        .statusCode(200)
        .extract()
        .response()
        .asString();
        JsonPath js = new ReUsableMethod().rowToJson(response);
        String id = js.get("ID");
        System.out.println("Book ID: " + id);
        
    }
    //this method is used to get the data from the excel file
    @DataProvider(name="BooksData")
    public Object[][] getData() {
        return new Object[][] {
            { "Learn Appium Automation with Java1 kmm", "bcd", "2926312", "John foer1" },
            { "Learn Appium Automation with Java2 mmk", "bcd", "2926323", "John foer2" },
            { "Learn Appium Automation with Java3 kmm", "bcd", "2926334", "John foer3" },
            { "Learn Appium Automation with Java4 kmm", "bcd", "2926345", "John foer4" },
            { "Learn Appium Automation with Java5 mmk", "bcd", "2926356", "John foer5" },
            { "Learn Appium Automation with Java6 mmk", "bcd", "2926367", "John foer6" },
            { "Learn Appium Automation with Java7 mmk", "bcd", "2926378", "John foer7" },
            { "Learn Appium Automation with Java8 mmk", "bcd", "2926389", "John foer8" },
            { "Learn Appium Automation with Java9 mmk", "bcd", "2926390", "John foer9" },
            { "Learn Appium Automation with Java10 mmk", "bcd", "29263101", "John foer10" },
        };
    }
}
