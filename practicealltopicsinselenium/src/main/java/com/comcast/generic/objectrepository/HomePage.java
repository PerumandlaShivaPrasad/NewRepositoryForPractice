package com.comcast.generic.objectrepository;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
     @FindBy(xpath="//a[@href='index.php?module=Accounts&action=index']")
     private WebElement organizations;
     
     public HomePage(WebDriver driver) {
    	 PageFactory.initElements(driver, this);
     }
     public WebElement getUsername() {
    	 return organizations;
     }
     public void clickOrganizations() {
    	 organizations.click();
     }
}
