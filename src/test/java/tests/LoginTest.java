package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;

public class LoginTest extends BaseTest {

    @Test
    public void loginValidationTest(){

        LoginPage loginPage = new LoginPage(driver);

        loginPage.enterEmail("admin@yourstore.com");
        loginPage.enterPassword("admin");
        loginPage.clickLogin();

        System.out.println(driver.getTitle());
        Assert.assertEquals(driver.getTitle(),"Just a moment...");
    }
}
