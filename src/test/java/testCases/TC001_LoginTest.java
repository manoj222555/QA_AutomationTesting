
package testCases;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pageObjects.LoginPage;

public class TC001_LoginTest {

    WebDriver driver;
    LoginPage loginPage;

    @BeforeMethod
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://practicetestautomation.com/practice-test-login/"); // 🔹 Change this to your actual URL
        loginPage = new LoginPage(driver);
    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }

    // 1️⃣ Login with valid credentials
    @Test(priority = 1)
    public void loginWithValidCredentials() {
        loginPage.login("student", "Password123");
        String msg = loginPage.getMessage();
        Assert.assertEquals(msg, "Congratulations student. You successfully logged in!");
    }

    // 2️⃣ Login with invalid username
    @Test(priority = 2)
    public void loginWithInvalidUsername() {
        loginPage.login("wrongUser", "Password123");
        String msg = loginPage.getMessage2();
        Assert.assertEquals(msg, "Your username is invalid!");
    }

    // 3️⃣ Login with invalid password
    @Test(priority = 3)
    public void loginWithInvalidPassword() {
        loginPage.login("student", "wrongPass");
        String msg = loginPage.getMessage2();
        Assert.assertEquals(msg, "Your password is invalid!");
    }

    // 4️⃣ Login with blank fields
    @Test(priority = 4)
    public void loginWithBlankFields() {
        loginPage.login("", "");
        String msg = loginPage.getMessage2();
        Assert.assertEquals(msg, "Your username is invalid!");
    }

    // 5️⃣ Logout functionality
    @Test(priority = 5)
    public void logoutFunctionality() {
        loginPage.login("student", "Password123");
        loginPage.clickLogout();
        String currentUrl = driver.getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("login"), "User should be redirected to login page after logout");
    }
}



