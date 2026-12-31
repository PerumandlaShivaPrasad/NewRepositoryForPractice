package com.comcast.orgtest;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

import com.comcast.generic.fileutility.ExcelUtility;
import com.comcast.generic.fileutility.FileUtility;
import com.comcast.generic.javautility.WebDriverUtility;
import com.comcast.generic.objectrepository.CreateOrganisation;
import com.comcast.generic.objectrepository.HomePage;
import com.comcast.generic.objectrepository.LoginPage;

public class CreateOrganisationTest {
     @Test
     public void createOrganisationtest() throws IOException, InterruptedException {
    	 FileUtility file = new FileUtility();
    	 ExcelUtility excel = new ExcelUtility();
    	 WebDriverUtility web = new WebDriverUtility();
    	 String browser = file.getDataFromPropertiesFile("browser");
    	 String url = file.getDataFromPropertiesFile("url");
    	 String username = file.getDataFromPropertiesFile("username");  
    	 String password = file.getDataFromPropertiesFile("password");
    	 String orgName = excel.getDataFromExcel("org", 1, 2)+web.getRandomNumber(20000);
    	 System.out.println(orgName);
    	 WebDriver driver = null;
    	 if(browser.equals("chrome")) {
    		 driver = new ChromeDriver();
    	 }else if(browser.equals("edge")) {
    		 driver = new EdgeDriver();
    	 }else if(browser.equals("firefox")) {
    		 driver = new FirefoxDriver();
    	 }else {
    		 driver = new ChromeDriver();
    	 }
    	 driver.get(url);
    	 driver.manage().window().maximize();
    	 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    	 LoginPage login = new LoginPage(driver);
    	 login.login(username, password);
    	 HomePage home = new HomePage(driver);
    	 home.clickOrganizations();
    	 CreateOrganisation co = new CreateOrganisation(driver);
    	 co.createOrganisation(orgName);
    	 Thread.sleep(3000);
    	 driver.quit();
     }
}
