import activities.login_activity.LoginImplementation;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import selenium.base.SeleniumBaseTest;
import java.net.MalformedURLException;

public class LoginTest  extends SeleniumBaseTest {

    LoginImplementation loginImplementation;

/*
@BeforeTest
*/
    public void setUp() throws MalformedURLException {
        initSingleDriver();
        loginImplementation = new LoginImplementation();
    }

    @Test
    public void phase1WithoutEmail() throws InterruptedException, MalformedURLException {
        setUp();
        loginImplementation.WithoutEmail();
    }

    @Test
    public void phase2WithoutPassword() throws InterruptedException {
        loginImplementation.WithoutPassword();
    }

    @Test
    public void phase3WithNotRegisteredEmail() throws InterruptedException {
        loginImplementation.WithNotRegisteredEmail();
    }

    @Test
    public void phase4WithWrongPassword() throws InterruptedException {
        loginImplementation.WithWrongPassword();
    }
    @Test
    public void phase5WithWrongEmailFormat() throws InterruptedException {
        loginImplementation.WithWrongEmailFormat();
    }
    @Test
    public void phase6WithWrongPasswordLength() throws InterruptedException {
        loginImplementation.WithWrongPasswordLength();
    }
    @Test
    public void phase7fillHappyScenario() throws InterruptedException {
        loginImplementation.fillHappyScenario("mahmoud@rytalo.com", "123456");
        driver.quit();

    }



}
