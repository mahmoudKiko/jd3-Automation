package activities.login_activity;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.support.ui.ExpectedConditions;
import selenium.base.SeleniumBaseTest;
import selenium.utility.ElementCSS;
import selenium.utility.ElementID;
import selenium.utility.ElementXpath;

public class LoginScenario extends SeleniumBaseTest {

    By email = By.id(ElementID.EMAIL_LOGIN);
    By password = By.xpath(ElementXpath.PASSWORD_LOGIN);
    By loginBtn = By.cssSelector(ElementCSS.LOGINBTN);

    public LoginScenario() {
        enterLogin();
        //driver.switchTo().frame(0);
    }

    public void enterLogin() {
         //BrowserActions.navigateToURL(driver, Strings.LOGIN_URL);

        driver.get("https://jd3tv-staging.genwin.net/login");
        driver.manage().window().maximize();
        JavascriptExecutor js = (JavascriptExecutor) driver;
       // js.executeScript("document.body.style.zoom='120%'");
    }

    public void enterFillEmail(String mail) {
        wait.until(ExpectedConditions.presenceOfElementLocated(email)).sendKeys(mail);
    }

    public void enterFillPassword(String pass) {
        wait.until(ExpectedConditions.presenceOfElementLocated(password)).sendKeys(pass);
    }

    public void clickOnLoginBtn() {
        wrapper.ClickButtonUsingJavaScript(driver, loginBtn);
    }

    public void clearAll() {
        clearField(SeleniumBaseTest.driver.findElement(email));
        clearField(SeleniumBaseTest.driver.findElement(password));
    }

}
