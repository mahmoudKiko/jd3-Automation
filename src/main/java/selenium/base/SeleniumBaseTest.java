package selenium.base;

import com.shaft.gui.browser.BrowserFactory;
import com.shaft.gui.element.ElementActions;
import constants.UserData;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.asserts.SoftAssert;
import selenium.Wrapper;
import java.net.MalformedURLException;
import java.net.URL;

public class SeleniumBaseTest {

    public static WebDriver driver, mailDriver;
    public static UserData user;
    public static Actions builder;
    public static JavascriptExecutor js;
    public static WebDriverWait wait;
    public static SoftAssert softAssert;
    public static Wrapper wrapper;
    public static boolean isEnglish = true;
    public static ElementActions elementActions;
/////

    public static final String UserName="mahmoudmohamed_dESj0n";
    public static final String AutomateKey="WkBBRRgescysXKGByX6L";
    public static final String URL= "https://"+UserName+":"+AutomateKey+"@hub-cloud.browserstack.com/wd/hub";

    //////


    public static void initSingleDriver() throws MalformedURLException {

        ////
        DesiredCapabilities capabilities = new DesiredCapabilities();
        capabilities.setCapability("os_version", "10");
        capabilities.setCapability("resolution", "1920x1080");
        capabilities.setCapability("browser", "Chrome");
        capabilities.setCapability("browser_version", "latest");
        capabilities.setCapability("os", "Windows");
        capabilities.setCapability("name", "Login scenario dark and happy"); // test name
        capabilities.setCapability("build", "ResetPassword"); // CI/CD job or build name

/*
        capabilities.setCapability("browserstack.networkLogs", "true");
        capabilities.setCapability("browserstack.debug", "true");
        capabilities.setCapability("browserstack.video", "true");
        capabilities.setCapability("browserstack.console", "info");*/


        //open browser stack run remotely
        driver = new RemoteWebDriver(new URL(URL), capabilities);

        //open browser run local
        //driver = BrowserFactory.getBrowser();

        builder = new Actions(driver);
        js = (JavascriptExecutor) driver;
        wrapper = new Wrapper(driver);
        wait = new WebDriverWait(driver, 20);
        softAssert = new SoftAssert();
        elementActions = new ElementActions(driver);


    }

    public static void enterTab() {
        driver.switchTo().activeElement().sendKeys(Keys.TAB);
    }


    public void sendKeyToField(WebElement ele, String key) {
        wrapper.SendTextToElement((By) ele,key);
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
    public static void click(By element) {
        ElementActions.click(driver, element);
    }

    public void clearField(WebElement elem) {
        elem.clear();
    }




}
