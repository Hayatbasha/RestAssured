package org.example.base;

import io.restassured.RestAssured;
import io.restassured.http.Method;
import io.restassured.response.Response;
import org.example.constants.Endpoints;
import org.example.reports.ExtentManager;
import org.example.utils.ConfigReader;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;

import static io.restassured.RestAssured.given;

public class BaseTest extends ExtentManager {
    protected String createdId;
    @BeforeTest
    public void start(){
        RestAssured.baseURI=   ConfigReader.readProperty("baseURI");
    }

    @AfterMethod
    public void tearDown(){
        System.out.println("createdId → " + createdId);  // ← what is createdId?
        if(createdId != null){
            Response resp = given()
                    .when()
                    .delete(Endpoints.EMPLOYEES + "/" + createdId);
            System.out.println("Delete status → " + resp.statusCode());  // ← what status?
            createdId = null;
        }
    }

}
