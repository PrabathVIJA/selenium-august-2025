package org.automation.pom.base;

import java.io.File;

import org.apache.commons.io.FileUtils;
import org.automation.pom.factory.DriverManager;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseTest {

	protected WebDriver driver;

	@BeforeMethod
	public void startDriver() {
		driver = new DriverManager().initializeDriver();

	}

	@AfterMethod
	public void quitDriver(ITestResult result)
	{
	    if (result.getStatus() == ITestResult.FAILURE) {
	        try {
	            // ✅ create folder name
	            String folderName = "test-output" + File.separator + "screenshots";
	            new File(folderName).mkdirs(); // create folder if not exists

	            // ✅ build file name with method name + timestamp
	            String methodName = result.getMethod().getMethodName();
	            String timeStamp = new java.text.SimpleDateFormat("yyyyMMdd_HHmmss").format(new java.util.Date());
	            String fileName = methodName + "_" + timeStamp + ".png";

	            // ✅ capture screenshot
	            File srcFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
	            File destFile = new File(folderName + File.separator + fileName);

	            // ✅ save screenshot
	            FileUtils.copyFile(srcFile, destFile);

	            System.out.println("✅ Screenshot saved at: " + destFile.getAbsolutePath());
	        } catch (Exception e) {
	            System.out.println("❌ Could not save screenshot: " + e.getMessage());
	        }
	    }

		driver.quit();
	}
	
	
}
