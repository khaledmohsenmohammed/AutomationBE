package org.example;
import io.restassured.path.json.JsonPath;
import files.Payload;
import org.testng.annotations.Test;
import org.testng.Assert;


public class SumValidation {
    
    @Test
    public void sumValidation() {
        JsonPath js = new JsonPath(Payload.coursePrice());
        int sum = 0;
        int coursesCount = js.get("courses.size()");
        for(int i=0; i<coursesCount; i++) {
            int coursePrice = js.get("courses[" + i + "].price");
            int courseCopies = js.get("courses[" + i + "].copies");
            sum = sum + (coursePrice * courseCopies);
    }
    System.out.println("Sum of all course prices: " + sum);
    int purchaseAmount = js.get("dashboard.purchaseAmount");
    System.out.println("Purchase amount: " + purchaseAmount);
    Assert.assertEquals(sum, purchaseAmount);
    }
}
