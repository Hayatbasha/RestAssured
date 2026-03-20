package org.example.reports;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import java.lang.reflect.Method;

public class ExtentManager {
    ExtentReports extent;
    ExtentTest test;

    @BeforeSuite
    public void setUpReport(){
        ExtentSparkReporter spark = new ExtentSparkReporter("reports/index.html");
        extent = new ExtentReports();
        extent.attachReporter(spark);
    }

    @AfterSuite
    public void tearDownReport(){
        extent.flush();
    }

    @BeforeMethod
    public void startTest(Method method){
        test = extent.createTest(method.getName());
    }
    @AfterMethod
    public void logResult(ITestResult result){
        if(result.getStatus()==ITestResult.SUCCESS){
            test.pass("Test Passed");
        }
        else if(result.getStatus()==ITestResult.FAILURE){
            test.fail("Test Failed");
        }
        else if(result.getStatus()==ITestResult.SKIP){
            test.skip("Test Skipped");
        }
    }
}
