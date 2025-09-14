package org.example;

import io.restassured.path.json.JsonPath;

public class ReUsableMethod {

    public JsonPath rowToJson(String row) {
        JsonPath js = new JsonPath(row);
        return js;
    }
    
}
