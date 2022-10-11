package activities.payment;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import selenium.base.SeleniumBaseTest;
import selenium.utility.ElementLink;
import selenium.utility.ElementXpath;

public class PaymentMethodScenario extends SeleniumBaseTest {

    By profile = By.xpath(ElementXpath.PROFILE);
    By paymentMethod = By.linkText(ElementLink.PAYMENT_METHOD);
    By addNewCard = By.linkText(ElementLink.ADD_NEW_CARD);
    By fullName = By.xpath(ElementXpath.NAME_PAYMENT_METHOD);
    By addressField = By.xpath(ElementXpath.ADDRESS);
    By countryExpen = By.xpath(ElementXpath.COUNTRY_EXPENDABLE_PAYMENT);
    By stateExpen = By.xpath(ElementXpath.STATE_EXPENDABLE_PAYMENT);
    By stateExpenChosse = By.xpath(ElementXpath.STATE_EXPENDABLE_PAYMENT_CHOSSE);
    By cityField = By.xpath(ElementXpath.CITY_EXPENDABLE);
    By zipField = By.xpath(ElementXpath.ZIP_EXPENDABLE);
    By saveBtn = By.xpath(ElementXpath.SAVE_BTN);

    public void clickOnProfile() {
        click(profile);
       // wrapper.ClickButtonUsingJavaScript(driver, profile);
    }

    public void clickOnPaymentMethod() {
        click(paymentMethod);
       // wrapper.ClickButtonUsingJavaScript(driver, paymentMethod);
    }

    public void clickOnAddNewCard() {
        click(addNewCard);
       //wrapper.ClickButtonUsingJavaScript(driver, addNewCard);
    }

    public void enterUserName(String username) throws InterruptedException {
        wait.until(ExpectedConditions.presenceOfElementLocated(fullName)).sendKeys(username);
        Thread.sleep(1200);

    }

    public static void enterCardNumber(String cardNum) {
        driver.switchTo().frame(2);
        WebElement cardNumberElm = getBamboraNumber();
        for (int i = 0; i < cardNum.length(); i++) {
            char c = cardNum.charAt(i);
            String s = String.valueOf(c);
            cardNumberElm.sendKeys(s);
            try {
                Thread.sleep(250);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        System.out.println(cardNumberElm.getText());
    }


    public static void enterCardDate(String cardDate) {
        WebElement bamboraDate = getBamboraDate();
        for (int i = 0; i < cardDate.length(); i++) {
            char c = cardDate.charAt(i);
            String s = String.valueOf(c);
            bamboraDate.sendKeys(s);
            try {
                Thread.sleep(400);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        System.out.println(bamboraDate.getText());
    }

    public static void enterCvv(String cardCvv) {
        WebElement bamboraCVV = getBamboraCVV();
        for (int i = 0; i < cardCvv.length(); i++) {
            char c = cardCvv.charAt(i);
            String s = String.valueOf(c);
            bamboraCVV.sendKeys(s);
            try {
                Thread.sleep(400);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        driver.switchTo().defaultContent();
    }

    public static WebElement getBamboraNumber() {
        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        enterTab();
        try {
            return wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(driver.switchTo().activeElement()))
                    .switchTo().activeElement();
        } catch (Exception ex) {
            return driver.switchTo().activeElement();
        }
    }

    public static WebElement getBamboraDate() {
        enterTab();
        return driver.switchTo().activeElement();
    }

    public static WebElement getBamboraCVV() {
        enterTab();
        return driver.switchTo().activeElement();
    }

    public void enterAddress(String address) {
        wait.until(ExpectedConditions.presenceOfElementLocated(addressField)).sendKeys(address);
    }

    public void enterCountry(String country) {
        wait.until(ExpectedConditions.presenceOfElementLocated(countryExpen)).sendKeys(country);
    }

    public void enterState(String state){
        try {
            wait.until(ExpectedConditions.presenceOfElementLocated(stateExpen)).sendKeys(state);
        } catch (Exception ex) {
            wait.until(ExpectedConditions.presenceOfElementLocated(stateExpenChosse)).sendKeys(state);
        }
    }

    public void enterCity(String city) {
        wait.until(ExpectedConditions.presenceOfElementLocated(cityField)).sendKeys(city);
    }

    public void enterZip(String zip) {
        wait.until(ExpectedConditions.presenceOfElementLocated(zipField)).sendKeys(zip);
    }

    public void clickOnSubmit() throws InterruptedException {
        click(saveBtn);
       // wrapper.ClickButtonUsingJavaScript(driver, saveBtn);
        Thread.sleep(3000);

    }
}