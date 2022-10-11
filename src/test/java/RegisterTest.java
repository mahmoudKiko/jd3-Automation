import activities.register_activity.RegisterImplementation;
import activities.register_activity.RegisterMails;
import org.testng.annotations.*;
import selenium.base.SeleniumBaseTest;

import java.net.MalformedURLException;

public class RegisterTest extends SeleniumBaseTest {

    RegisterImplementation registerImplementation;
    RegisterMails registerMails;

//@BeforeTest
    public void setUp() throws MalformedURLException {
        initSingleDriver();
        registerImplementation = new RegisterImplementation();
    }

    @Test
    public void phase1WithoutFullName() throws InterruptedException, MalformedURLException {
        setUp();
        registerImplementation.withoutFullName();
    }

    @Test
    public void phase2WithoutEmail() throws InterruptedException {
        registerImplementation.withoutEmail();
    }

    @Test
    public void phase3OnlyFillName() throws InterruptedException {
        registerImplementation.onlyFillName();
    }

    @Test
    public void phase4InvalidEmailFormat() throws InterruptedException {
        registerImplementation.invalidEmailFormat();
    }

    @Test
    public void phase5PreviouslyRegisteredEmail() throws InterruptedException {
        registerImplementation.previouslyRegisteredEmail();
    }

    @Test
    public void phase6PasswordLessThan6Char() throws InterruptedException {
        registerImplementation.PaawordLessThan6Char();
    }

    @Test
    public void phase7Happyscenario() throws InterruptedException {
        registerImplementation.fillHappyScenario();
        registerMails = new RegisterMails(registerImplementation.getEmailId());
        registerImplementation.verifyEmail();
        //driver.quit();
    }


   /* @AfterMethod
    public void afterTest() throws InterruptedException {
        SeleniumBaseTest.driver.close();
    }*/

}