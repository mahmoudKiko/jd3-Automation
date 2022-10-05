package activities.forget_password_activity;

import org.openqa.selenium.By;
import org.testng.Assert;
import selenium.base.SeleniumBaseTest;

public class ForgetPasswordAssertion extends SeleniumBaseTest {

        String actual;

        String exceptedEmailFieldSuccess = "";
        String exceptedEmailFieldError = "The email field is required !";
        String exceptedEmailِNotValidError = "The email field must be a valid email !";


        String exceptedPasswordFieldIsRequired = "The password field is required";
        String exceptedPasswordConfirmationFieldIsRequired = "The password confirmation field is required";
        String exceptedPasswordConfirmationFieldIsShouldMatch = "The confirmation password should match password";
        String exceptedPasswordFieldAtleast6Characters = "The password field must be at least 6 characters";

        String  exceptedEmailِAndPasswordError = "Please check your email and password !";


    public void assertEamilField(String Email) {
            actual = driver.findElement(By.id("inputemail-feedback")).getText();
            Assert.assertEquals(actual, Email);
            System.out.println("passed");
            System.out.println(actual);
        }


        public void assertPasswordFieldInReset(String Email) {
            actual = driver.findElement(By.id("input-password-feedback")).getText();
            Assert.assertEquals(actual, Email);
            System.out.println("passed");
            System.out.println(actual);
        }

        public void assertPasswordConfirmationFieldInReset(String Email) {
            actual = driver.findElement(By.id("input-password-confirmation-feedback")).getText();
            Assert.assertEquals(actual, Email);
            System.out.println("passed");
            System.out.println(actual);
        }

    public  void assertEmailAndPasswordField(String password) {
        actual = driver.findElement(By.cssSelector(".text-danger")).getText();
        Assert.assertEquals(actual, password);
        System.out.println("passed");
        System.out.println(actual);
    }


}
