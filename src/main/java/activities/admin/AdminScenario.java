package activities.admin;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import selenium.base.SeleniumBaseTest;
import selenium.utility.ElementCSS;
import selenium.utility.ElementXpath;
import selenium.utility.Strings;

import java.awt.*;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;

public class AdminScenario extends SeleniumBaseTest {

    By emailAdmin = By.xpath(ElementXpath.EMAIL_LOGIN_ADMIN);
    By passwordAdmin = By.xpath(ElementXpath.PASSWORD_LOGIN_ADMIN);
    By loginAdminBtn = By.cssSelector(ElementCSS.LOGIN_ADMIN_BTN);


    By productName = By.cssSelector(ElementCSS.PRODUCT_NAME);
    By productSummary = By.xpath(ElementXpath.PRODUCT_SUMMARY);
    By productTag = By.cssSelector(ElementCSS.PRODUCT_TAG);
    By nextBtn = By.cssSelector(ElementCSS.NEXT_BTN);

    By uplodeImage = By.xpath(ElementXpath.UPLOADEIMAGE);


    public AdminScenario() {
        enterLogin();
    }

    public void enterLogin() {
        driver.get(Strings.ADMIN_LOGIN_URL);
        driver.manage().window().maximize();
        JavascriptExecutor js = (JavascriptExecutor) driver;
        //js.executeScript("document.body.style.zoom='120%'");
    }

    public void enterFillEmail(String mail) {
        wait.until(ExpectedConditions.presenceOfElementLocated(emailAdmin)).sendKeys(mail);
    }

    public void enterFillPassword(String pass) {
        wait.until(ExpectedConditions.presenceOfElementLocated(passwordAdmin)).sendKeys(pass);
    }

    public void clickOnLoginBtn() {
        wrapper.ClickButtonUsingJavaScript(driver, loginAdminBtn);
    }

    public void openNewSong() {
        driver.get(Strings.NEW_SONG_URL);
    }

    public void enterFillNameProduct(String name) {
        wait.until(ExpectedConditions.presenceOfElementLocated(productName)).sendKeys(name);
    }

    public void enterFillSummaryProduct(String summary) {
        wait.until(ExpectedConditions.presenceOfElementLocated(productSummary)).sendKeys(summary);
    }


    public void enterFillTagProduct(String tag) {
        wait.until(ExpectedConditions.presenceOfElementLocated(productTag)).sendKeys(tag, Keys.ENTER);
    }

    public void clickOnNextBtn() {
        wrapper.ClickButtonUsingJavaScript(driver, nextBtn);
    }

    public void uplodeImage() throws InterruptedException, AWTException {

        WebElement browser = driver.findElement(uplodeImage);
        browser.click();

        Thread.sleep(2000);

        StringSelection ss = new StringSelection("C:\\Users\\test.png");
        Toolkit.getDefaultToolkit().getSystemClipboard().setContents(ss, null);

        Robot robot = new Robot();
        robot.keyPress(KeyEvent.VK_ENTER);
        robot.keyRelease(KeyEvent.VK_ENTER);
        robot.keyPress(KeyEvent.VK_CONTROL);
        robot.keyPress(KeyEvent.VK_V);
        robot.keyRelease(KeyEvent.VK_V);
        robot.keyRelease(KeyEvent.VK_CONTROL);
        robot.keyPress(KeyEvent.VK_ENTER);
        robot.keyRelease(KeyEvent.VK_ENTER);
        Thread.sleep(2000);
        driver.findElement(By.cssSelector(".btn-success")).click();

    }


}
