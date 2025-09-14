package org.example;

import io.restassured.path.json.JsonPath;
import files.Payload;

public class ComplexJsonPath {
    public static void main(String[] args) {
     JsonPath js = new JsonPath(Payload.coursePrice());
     // 1. Print No of courses returned by API
        int coursesCount = js.get("courses.size()");
        System.out.println("Number of courses returned by API: " + coursesCount);
    // print purchase amount
    int purchaseAmount = js.get("dashboard.purchaseAmount");
    System.out.println("Purchase amount: " + purchaseAmount);
    //print title of the first course
    String firstCourseTitle = js.get("courses[0].title");
    System.out.println("Title of the first course: " + firstCourseTitle);
    //print all course titles and their prices
    for(int i=0; i<coursesCount; i++) {
        String courseTitle = js.get("courses[" + i + "].title");
        int coursePrice = js.get("courses[" + i + "].price");
        System.out.println("Title of the course: " + courseTitle + " and price: " + coursePrice);
    }
    //print no of copies sold by RPA course
    int rpaCopies = js.get("courses.find{it.title=='RPA'}.copies");
    System.out.println("Number of copies sold by RPA course: " + rpaCopies);
    }

}