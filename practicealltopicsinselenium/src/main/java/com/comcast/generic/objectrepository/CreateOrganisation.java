package com.comcast.generic.objectrepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CreateOrganisation {
    @FindBy(xpath="//img[@title='Create Organization...']")
    private WebElement plus;
    
    @FindBy(name="accountname")
    private WebElement orgname;
    
    @FindBy(xpath="(//input[@title='Save [Alt+S]'])[1]")
    private WebElement save;
    
    public CreateOrganisation(WebDriver driver) {
   	 PageFactory.initElements(driver, this);
    }
    public WebElement getPlus() {
   	 return plus;
    }
    public WebElement getOrgname() {
      	 return orgname;
      }
    public WebElement getSave() {
     	 return save;
     }
    public void createOrganisation(String on) {
    	plus.click();
    	orgname.sendKeys(on);
    	save.click();
    }
}
