package org.example.tests;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
//import static io.restassured.RestAssured.*;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.restassured.RestAssured;
import io.restassured.http.Method;
import io.restassured.module.jsv.JsonSchemaValidator;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.example.base.BaseTest;
import org.example.constants.Endpoints;
import org.example.pojo.Employee;
import org.example.utils.DataProviders;
import org.testng.annotations.Test;


import java.io.File;
import java.io.IOException;
import java.util.Map;
import java.util.UUID;

public class RestAssuredBasics extends BaseTest {

    @Test
    public void getAllEmployees() {


        given()
                .when()
                .get("/employees")
                .then()
                .statusCode(200)
                .log().all();
    }

    @Test
    public void validateJsonSchema() {
        File inputStream = new File("src/test/resources/input.json");
        //FieldUtils.readField()

        given().baseUri("http://localhost:3000").when().get("/employees").then().assertThat()
                .statusCode(200).body(JsonSchemaValidator.matchesJsonSchemaInClasspath("inputSchema.json"));

    }

    @Test
    public void createAnEmployee() {
      /*  RestAssured.baseURI = "http://localhost:3000";
        RequestSpecification spec = given().header("Content-Type", "application/json").body(" {\n" +
                "      \"id\": \"112\",\n" +
                "      \"firstName\": \"John\",\n" +
                "      \"lastName\": \"Cena\",\n" +
                "      \"email\": \"john.doe@example.com\",\n" +
                "      \"department\": \"Engineering\",\n" +
                "      \"salary\": 75000,\n" +
                "      \"isActive\": true\n" +
                "    }");
        File inputStream = new File("src/test/resources/input.json");
        inputStream.
        Response response = spec.request(Method.POST, "/employees");
        response.then().log().all();*/
    }

    @Test
    public void deleteAnEmployee() {
        RestAssured.baseURI = "http://localhost:3000";
        RequestSpecification spec = given().header("Content-Type", "application/json");
        Response response = spec.request(Method.DELETE, "/employees/112");
        response.then().log().all();
    }

    @Test
    public void updateAnEmployee() {
        RestAssured.baseURI = "http://localhost:3000";
        RequestSpecification spec = given().header("Content-Type", "application/json").body(" {\n" +
                "      \"email\": \"hayat.basha@example.com\",\n" +
                "      \"department\": \"Engineering\",\n" +
                "      \"salary\": 75000,\n" +
                "      \"isActive\": true\n" +
                "    }");
        Response response = spec.request(Method.PUT, "/employees/101");
        response.then().log().all();
    }

    @Test
    public void createAnEmployeeUSingPOJO() {
        Employee emp = new Employee();
        emp.setId("121");
        //  emp.setFirstName("Hayat");
        emp.setLastName("Basha");
        emp.setEmail("basha52@gmail.com");
        emp.setSalary(83000);
        emp.setDepartment("QA");
        emp.setIsActive(true);
        RestAssured.baseURI = "http://localhost:3000";
        RequestSpecification spec = given().header("Content-Type", "application/json").body(emp);
        Response response = spec.request(Method.POST, "/employees/");
        Employee employee = response.as(Employee.class);
        System.out.println(employee.getFirstName());
    }

    @Test
    public void createAnEmployeeUsingTestData() throws IOException {
        File stream = new File("src/test/resources/testData.json");
        ObjectMapper mapper = new ObjectMapper();
       JsonNode firstEmployee = mapper.readTree(stream).get("employees").get(1);
Employee e = mapper.readValue(firstEmployee.toString(), Employee.class);
        e.setId(UUID.randomUUID().toString());
       String reqBody = mapper.writeValueAsString(e);
      RequestSpecification spec = given().header("Content-Type","application/json").body(reqBody);
      Response resp =  spec.request(Method.POST, Endpoints.EMPLOYEES);
       Employee emp = resp.as(Employee.class);
       createdId = emp.getId();
       System.out.println(emp.toString());
    }
@Test(dataProvider = "employeeData",dataProviderClass = DataProviders.class)
public void createAnEmployeeUsingDataProvider(Map<String,Object> empData) throws JsonProcessingException {

       // String id = empData.get("???").toString();

        // Step 2 — convert map to JSON string
        // hint — you know this! mapper.writeValueAsString(???)

        // Step 3 — POST request
        // hint — same as before!
    empData.put("id", UUID.randomUUID().toString());

    ObjectMapper mapper = new ObjectMapper();
    String reqBody = mapper.writeValueAsString(empData);
   // String reqBody = mapper.writeValueAsString(e);
    RequestSpecification spec = given().header("Content-Type","application/json").body(reqBody);
    Response resp =  spec.request(Method.POST, Endpoints.EMPLOYEES);
    Employee emp = resp.as(Employee.class);
    createdId = emp.getId();
    System.out.println(emp.toString());
        // Step 4 — print result
        System.out.println("Created → " + empData.get("firstName"));
    }

    @Test
    public void createAnEmployeeUSingJackson() throws JsonProcessingException {
        Employee emp = new Employee();
        emp.setId("1");
        emp.setFirstName("Ha");
        emp.setLastName("Baa");
        emp.setEmail("bash52@gmail.com");
        emp.setSalary(80550);
        emp.setDepartment("QA");
        emp.setIsActive(true);

        ObjectMapper mapper = new ObjectMapper();
        String e = mapper.writeValueAsString(emp);
        //RestAssured.baseURI = "http://localhost:3000";
        Response response = given().header("Content-Type", "application/json").body(e).when().post("/employees");
        //  Response response = spec.request(Method.POST,"/employees/");
        String el = response.asString();
        Employee em = mapper.readValue(el, Employee.class);

        System.out.println(em.getId());
        System.out.println(em.getFirstName());
        System.out.println(em.getLastName());
        System.out.println(em.getEmail());
        System.out.println(em.getSalary());
        System.out.println(em.getIsActive());


        // System.out.println(employee.getFirstName());
    }

    @Test
    public void validatingResponses() throws JsonProcessingException {
        given()
                .baseUri("http://localhost:3000")
                .when()
                .get("/employees")
                .then()
                .statusCode(200)
                .body("[0].firstName",equalTo("haa")).log().all();


    }
}