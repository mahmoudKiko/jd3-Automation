package activities.payment;

import org.openqa.selenium.By;
import org.testng.Assert;
import selenium.base.SeleniumBaseTest;

public class PaymentAssertion extends SeleniumBaseTest {

    String actual;

    String exceptedNameFieldSuccess = "";
    String exceptedCardNumberFieldSuccess = "";
    String exceptedDateFieldSuccess = "";
    String exceptedCvvFieldSuccess = "";
    String exceptedAddressFieldSuccess = "";
    String exceptedStateFieldSuccess = "";
    String exceptedCityFieldSuccess = "";
    String exceptedPostalFieldSuccess = "";

    public void assertFullNameField(String fullName) {
        actual = driver.findElement(By.id("input-name-feedback")).getText();
        Assert.assertEquals(actual, fullName);
        System.out.println("passed");
        System.out.println(actual);
    }

    public void assertCardNumber(String card) {
        actual = driver.findElement(By.cssSelector("#cc-number .text-danger")).getText();
        Assert.assertEquals(actual, card);
        System.out.println("passed");
        System.out.println(actual);
    }

    public void assertDate(String date) {
        actual = driver.findElement(By.cssSelector("#cc-expiration-date .text-danger")).getText();
        Assert.assertEquals(actual, date);
        System.out.println("passed");
        System.out.println(actual);
    }

    public void assertCvv(String cvv) {
        actual = driver.findElement(By.cssSelector("#cc-cvd .text-danger")).getText();
        Assert.assertEquals(actual, cvv);
        System.out.println("passed");
        System.out.println(actual);
    }

    public void assertAddress(String address) {
        actual = driver.findElement(By.id("input-address-feedback")).getText();
        Assert.assertEquals(actual, address);
        System.out.println("passed");
        System.out.println(actual);
    }

    public void assertState(String state) {
        actual = driver.findElement(By.id("input-state-feedback")).getText();
        Assert.assertEquals(actual, state);
        System.out.println("passed");
        System.out.println(actual);
    }

    public void assertCity(String city) {
        actual = driver.findElement(By.id("input-city-feedback")).getText();
        Assert.assertEquals(actual, city);
        System.out.println("passed");
        System.out.println(actual);
    }

    public void assertPostal(String postal) {
        actual = driver.findElement(By.id("input-postalcode-feedback")).getText();
        Assert.assertEquals(actual, postal);
        System.out.println("passed");
        System.out.println(actual);
    }
}