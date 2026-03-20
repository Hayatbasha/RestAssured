package org.example.utils;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.example.pojo.Employee;
import org.testng.annotations.DataProvider;

import java.io.File;
import java.util.Map;

public class DataProviders {

    @DataProvider(name = "employeeData")
    public Object[][] getData() throws Exception {

        // Step 1 — create File and ObjectMapper (you know this!)
        File file = new File("src/test/resources/testData.json");
        ObjectMapper mapper = new ObjectMapper();
        JsonNode firstEmployee = mapper.readTree(file).get("employees");
       // Employee e = mapper.readValue(firstEmployee.toString(), Employee.class);

        // Step 2 — read employees from testdata.json (you know this!)


        // Step 3 — create Object[][] with size() and 1 column
        Object[][] data = new Object[firstEmployee.size()][1];

        // Step 4 — loop and convert each employee to Map
        for(int i = 0; i < firstEmployee.size(); i++){
            Map<String, Object> empMap = mapper.convertValue(firstEmployee.get(i),
            new TypeReference<Map<String, Object>>(){});
            data[i][0] = empMap;
        }

        return data;
    }

    public static void main(String[] args) throws Exception {
        DataProviders providers = new DataProviders();
       Object[][] data =  providers.getData();
        for(int i = 0; i < data.length; i++){
            System.out.println("Row " + i + " → " + data[i][0]);
        }
    }
}