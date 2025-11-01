
package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage {

    @FindBy(xpath="//input[@id='username']")
    private WebElement txtUsername;

    @FindBy(xpath="//input[@id='password']")
    private WebElement txtPassword;

    @FindBy(xpath="//button[@id='submit']")
    private WebElement btnLogin;

    @FindBy(xpath="//a[normalize-space()='Log out']")
    private WebElement btnLogout;

    @FindBy(xpath="//strong[contains(text(),'Congratulations student. You successfully logged i')]")
    private WebElement lblMessage;
    
    @FindBy(xpath="//div[@id='error']")
    private WebElement lblMessage2;

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public void setUsername(String username) {
        txtUsername.clear();
        txtUsername.sendKeys(username);
    }

    public void setPassword(String password) {
        txtPassword.clear();
        txtPassword.sendKeys(password);
    }

    public void clickLogin() {
        btnLogin.click();
    }

    public void clickLogout() {
        btnLogout.click();
    }

    public String getMessage() {
        return lblMessage.getText();
    }
    
    public String getMessage2() {
        return lblMessage2.getText();
    }

    public void login(String user, String pass) {
        setUsername(user);
        setPassword(pass);
        clickLogin();
    }
}



