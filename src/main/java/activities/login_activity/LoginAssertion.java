package activities.login_activity;

import org.openqa.selenium.By;
import org.testng.Assert;
import selenium.base.SeleniumBaseTest;

public class LoginAssertion extends SeleniumBaseTest {

     String actual;


    String exceptedEmailFieldSuccess = "";
    String exceptedPasswordFieldSuccess = "";
    String exceptedEmailFieldError = "Enter a valid email address !";
    String exceptedPasswordFieldError = "The password field is required";
    String  exceptedEmailِAndPasswordError = "Please check your email and password !";
    String exceptedPasswordLessThan6Characters = "The password field must be at least 6 characters";


    public void assertEamilField(String Email) {
        actual = driver.findElement(By.id("input-email-feedback")).getText();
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
    public void assertEmailAndPasswordField(String password) {
        actual = driver.findElement(By.cssSelector(".text-danger")).getText();
        Assert.assertEquals(actual, password);
        System.out.println("passed");
        System.out.println(actual);
    }

}
