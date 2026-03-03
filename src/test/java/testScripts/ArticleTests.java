package testScripts;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import base.BasePage;
import pages.III_DeleteArticlePage;
import pages.II_EditArticlePage;
import pages.I_NewArticlePage;
import pages.LoginPage;

@Test
public class ArticleTests {
    WebDriver driver;
    WebDriverWait wait;
    
    LoginPage loginPage; // New addition
    I_NewArticlePage newArt;
    II_EditArticlePage editArt;
    III_DeleteArticlePage deleteArt;

    @BeforeClass
    public void setup() {
        driver = BasePage.getDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        driver.get("https://conduit-realworld-example-app.fly.dev/#/login");
        
        // 1. Using separate login setup page
        loginPage = new LoginPage(driver);
        loginPage.login("Test001@gmail.com", "Test001");
        
        newArt = new I_NewArticlePage(driver);
        editArt = new II_EditArticlePage(driver);
        deleteArt = new III_DeleteArticlePage(driver);
    }

    @Test(priority = 1)
    public void testCreateArticle() {
        newArt.clickNewArticle();
        newArt.enterArticleDetails("POMTitles", "JSDesc", "JSBody", "JSTags");
        newArt.publish();
        
        // 2. Verification using PageFactory element
        Assert.assertTrue(newArt.getArticleContent(wait, "POMTitles").equalsIgnoreCase("POMTitles"), 
            "Article title does not match expected value.");
    }

    @Test(priority = 2)
    public void testEditArticle() {
        editArt.clickHomepageandglobalfeed();
        
        editArt.verifyArticleWithYear2026();
        editArt.clickArticleWithTitle(wait,"POMTitle");
        editArt.clickEdit();
        editArt.updateContent("EDITED");
        
        // 3. Verification using PageFactory element from edit page
        Assert.assertTrue(editArt.getArticleContent().contains("EDITED"));
    }

    

	    @Test(priority = 3)
	    public void testDeleteArticle() {
	        deleteArt.delete();
	        // Verify redirection to home/feed by checking for a specific element
	        Assert.assertTrue(driver.findElement(By.xpath("//*[@id=\"root\"]/main/div/div/div/div/div[1]/ul/li[1]")).isDisplayed());
	    }

	    @AfterClass
	    public void tearDown() {
	        BasePage.quitDriver();
	    }
	}

