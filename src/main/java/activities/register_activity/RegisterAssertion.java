package activities.register_activity;


import org.openqa.selenium.By;
import org.testng.Assert;
import selenium.base.SeleniumBaseTest;

public class RegisterAssertion extends SeleniumBaseTest {

    String actual;

    String exceptedNameFieldSuccess = "";
    String exceptedEmailFieldSuccess = "";
    String exceptedPasswordFieldSuccess = "";
    String exceptedNameFieldError = "Please enter your full name!";
    String exceptedEmailAlreadyExistsError = "Your email already exists, please Login!";
    String exceptedPasswordFieldError = "The password field is required!";
    String exceptedEmailFieldError = "Enter a valid email address!";

    String exceptedPasswordLessThan6Characters = "The password field must be at least 6 characters!";

    public void assertFullNameField(String fullName) {
        actual = driver.findElement(By.id("input-email-feedback")).getText();
        Assert.assertEquals(actual, fullName);
        System.out.println("passed");
        System.out.println(actual);
    }

    public void assertEamilAlreadyExists(String Email) {
        actual = driver.findElement(By.cssSelector(".input-group > .d-block")).getText();
        Assert.assertEquals(actual, Email);
        System.out.println("passed");
        System.out.println(actual);
    }

    public void assertEamilField(String Email) {
        actual = driver.findElement(By.cssSelector(".w-100:nth-child(2) #input-email-feedback")).getText();
        Assert.assertEquals(actual, Email);
        System.out.println("passed");
        System.out.println(actual);
    }

    public void assertPasswordField(String password) {
        actual = driver.findElement(By.id("input-password-feedback")).getText();
        Assert.assertEquals(actual, password);
        System.out.println("passed");
        System.out.println(actual);
    }
}