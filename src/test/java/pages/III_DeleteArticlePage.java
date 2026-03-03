package pages;

import org.openqa.selenium.Alert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class III_DeleteArticlePage {
    
    WebDriver driver;

    // --- PageFactory Locator ---
    @FindBy(xpath = "//button[contains(text(),'Delete Article')]")
    WebElement btnDelete;

    // --- Constructor ---
    public III_DeleteArticlePage(WebDriver driver) { 
        this.driver = driver; 
        // Essential for binding the @FindBy annotations to the WebElements
        PageFactory.initElements(driver, this);
    }

    // --- Action Method ---
    public void delete() {
        // Uses the initialized WebElement instead of driver.findElement
        btnDelete.click();
        
        // Browser alerts are handled via the driver, not PageFactory
        Alert alert = driver.switchTo().alert();
        alert.accept();
    }
}