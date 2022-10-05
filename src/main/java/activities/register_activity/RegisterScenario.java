package activities.register_activity;

import com.shaft.gui.browser.BrowserActions;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.support.ui.ExpectedConditions;
import selenium.base.SeleniumBaseTest;
import selenium.utility.ElementCSS;
import selenium.utility.ElementID;
import selenium.utility.ElementXpath;
import selenium.utility.Strings;

public class RegisterScenario extends SeleniumBaseTest {


    By userName = By.id(ElementID.NAME_REGISTER);
    By email = By.id(ElementID.EMAIL_REGISTER);
    By password = By.xpath(ElementXpath.PASSWORD);
    By createAccount = By.cssSelector(ElementCSS.REGISTERBTN);

    By openMail = By.xpath(ElementXpath.OPEN_MAIL);
    By openClickHere = By.xpath(ElementXpath.OPEN_CLICK_HERE);

    public RegisterScenario() {
        enterRegister();
        //driver.switchTo().frame(0);
    }

    public void enterRegister() {
       // BrowserActions.navigateToURL(driver, Strings.REGISTER_URL);

        driver.get("https://jd3tv-staging.genwin.net/register");
        driver.manage().window().maximize();

        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("document.body.style.zoom='120%'");


    }

    public void enterFillUserName(String username) {
        wait.until(ExpectedConditions.presenceOfElementLocated(userName)).sendKeys(username);
    }

    public void enterFillEmail(String mail) {
        wait.until(ExpectedConditions.presenceOfElementLocated(email)).sendKeys(mail);
    }

    public void enterFillPassword(String pass) {
        wait.until(ExpectedConditions.presenceOfElementLocated(password)).sendKeys(pass);
    }

    public void clickOnCreateAccount() {
        wrapper.ClickButtonUsingJavaScript(driver, createAccount);
    }

    public void clickOnEmail() {
        wrapper.ClickButtonUsingJavaScript(driver, openMail);
    }
    public void clickOnClickHere() {
        driver.switchTo().frame(0);

        wrapper.ClickButtonUsingJavaScript(driver, openClickHere);
    }

    public void clearAll() {
        clearField(SeleniumBaseTest.driver.findElement(userName));
        clearField(SeleniumBaseTest.driver.findElement(email));
        clearField(SeleniumBaseTest.driver.findElement(password));
    }

}