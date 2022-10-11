import activities.forget_password_activity.ForgetPasswordImplementation;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import selenium.base.SeleniumBaseTest;

import java.net.MalformedURLException;

public class ForgetPasswordTest extends SeleniumBaseTest {

    ForgetPasswordImplementation forgetPasswodImplementation;


    //@BeforeTest
    public void setUp() throws MalformedURLException {
        initSingleDriver();
        forgetPasswodImplementation = new ForgetPasswordImplementation();
    }

    @Test
    public void phase1WithoutEmail() throws InterruptedException, MalformedURLException {
       setUp();
        forgetPasswodImplementation.withoutEmail();
    }

  /*  @Test
    public void phase2WithNotRegisteredEmail() throws InterruptedException, MalformedURLException {
        forgetPasswodImplementation.WithNotRegisteredEmail();
    }
*/
    @Test
    public void phase3WithWrongEmailFormat() throws InterruptedException, MalformedURLException {
        forgetPasswodImplementation.WithWrongEmailFormat();
    }

    @Test
    public void phase4FillHappyScenario() throws InterruptedException, MalformedURLException {
        forgetPasswodImplementation.fillHappyScenario();
        forgetPasswodImplementation.checkEmail();
        forgetPasswodImplementation.emptyPasswordInResetPassword();
        forgetPasswodImplementation.passwordNotMatchingInResetPassword();
        forgetPasswodImplementation.passwordLessThan6CharInResetPassword();
        forgetPasswodImplementation.happyScenarioInResetPassword();
        //driver.quit();

    }

    @Test
    public void phase5LoginAfterReset() throws InterruptedException, MalformedURLException {
        forgetPasswodImplementation.loginAfterResetPasswordOldPassword();
        forgetPasswodImplementation.loginAfterResetPasswordNewPassword();
        driver.quit();
    }

}
