package activities.forget_password_activity;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.support.ui.ExpectedConditions;
import selenium.base.SeleniumBaseTest;
import selenium.utility.ElementCSS;
import selenium.utility.ElementID;
import selenium.utility.ElementXpath;

public class ForgetPasswordScenario extends SeleniumBaseTest {

    String link ="";
    By email_password = By.xpath(ElementXpath.FORGOT_PASSWORD);
    By loginBtn_password = By.cssSelector(ElementCSS.FORGET_PASSWORD_BTN);
    By openFirstEmail = By.xpath(ElementXpath.FIRST_EMAIL_FORGOT_PASSWORD);

    By password_Field = By.xpath(ElementXpath.RESET_PASSWORD);
    By confirmation_assword_Field = By.xpath(ElementXpath.CONFIRMATION_PASSWORD);
    By resetBtn = By.cssSelector(ElementCSS.RESET_PASSWORD_BTN);

    By email = By.id(ElementID.EMAIL_LOGIN);
    By password = By.xpath(ElementXpath.PASSWORD_LOGIN);
    By loginBtn = By.cssSelector(ElementCSS.LOGINBTN);

    public ForgetPasswordScenario() {
        enterForgot();
        //driver.switchTo().frame(0);
    }

    public void enterForgot() {
       // BrowserActions.navigateToURL(driver, Strings.FORFOT_URL);

        driver.get("https://jd3tv-staging.genwin.net/forget-password");

        driver.manage().window().maximize();
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("document.body.style.zoom='120%'");
    }

    public void enterFillEmail(String mail) {
        wait.until(ExpectedConditions.presenceOfElementLocated(email_password)).sendKeys(mail);
    }

    public void clickOnResetPasswordBtn() {
        wrapper.ClickButtonUsingJavaScript(driver, loginBtn_password);
    }

    public void clearAll() {
        clearField(SeleniumBaseTest.driver.findElement(email_password));
    }

    public void openEmail() {
        driver.get("https://www.mailinator.com/v4/public/inboxes.jsp?to="+"mil1664835458783");
    }

    public void openFirstEmail(){
        wrapper.ClickButtonUsingJavaScript(driver, openFirstEmail);
    }

    public void takeURL() throws InterruptedException {


        Thread.sleep(2200);
        driver.switchTo().frame(0);
        link = driver.findElement(By.cssSelector("p:nth-child(4)")).getText();
        System.out.println(link);

        String clearLink = link;
        clearLink = String.join("", clearLink.split("- This link will only be available for 24 hours."));
        System.out.println(clearLink);

        driver.get(clearLink);
    }

    public void enterFillPassword(String mail) {
        wait.until(ExpectedConditions.presenceOfElementLocated(password_Field)).sendKeys(mail);
    }

    public void enterFillConfirmationPassword(String mail) {
        wait.until(ExpectedConditions.presenceOfElementLocated(confirmation_assword_Field)).sendKeys(mail);
    }

    public void clickOnResetPassBtn() {
        wrapper.ClickButtonUsingJavaScript(driver, resetBtn);
    }

    public void clearAllInResetPassword() {
        clearField(SeleniumBaseTest.driver.findElement(password_Field));
        clearField(SeleniumBaseTest.driver.findElement(confirmation_assword_Field));

    }

    public void enterFillEmailAfterReset(String mail) {
        wait.until(ExpectedConditions.presenceOfElementLocated(email)).sendKeys(mail);
    }

    public void enterFillPasswordAfterReset(String pass) {
        wait.until(ExpectedConditions.presenceOfElementLocated(password)).sendKeys(pass);
    }

    public void clickOnLoginBtnAfterReset() {
        wrapper.ClickButtonUsingJavaScript(driver, loginBtn);
    }

    public void clearPassword() {
        clearField(SeleniumBaseTest.driver.findElement(password));
    }

}