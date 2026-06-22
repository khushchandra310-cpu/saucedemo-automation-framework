package Listeners;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class TestListener implements ITestListener {
	
	@Override
    public void onTestFailure(ITestResult result) {
        Object currentClass = result.getInstance();
        WebDriver driver = null;
        
        try {
            // 1. Get the field from the superclass (BaseTest)
            java.lang.reflect.Field field = currentClass.getClass().getSuperclass().getDeclaredField("driver");
            
            // 2. THE FIX: Bypass Java's package access restrictions
            field.setAccessible(true); 
            
            // 3. Extract the driver instance safely
            driver = (WebDriver) field.get(currentClass);
        } catch (Exception e) {
            e.printStackTrace();
        }

        if (driver != null) {
            String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
            String testName = result.getName();
            File srcFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            File destFile = new File("screenshots/" + testName + "_" + timestamp + ".png");
            try {
                FileUtils.copyFile(srcFile, destFile);
                System.out.println("Screenshot captured for failed test: " + testName);
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

}
