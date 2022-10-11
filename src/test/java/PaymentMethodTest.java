import activities.login_activity.LoginImplementation;
import activities.payment.PaymentMethodImplementation;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import selenium.base.SeleniumBaseTest;

import java.net.MalformedURLException;

public class PaymentMethodTest extends SeleniumBaseTest {

    LoginImplementation login;
    PaymentMethodImplementation PaymentMethodImplementation;

    @BeforeClass
    public void beforeRunning() throws InterruptedException ,MalformedURLException  {
        initSingleDriver();
        login = new LoginImplementation();
        login.fillHappyScenario("mahmoud@rytalo.com", "123456");
        PaymentMethodImplementation = new PaymentMethodImplementation();
    }

    @Test
    public void phase1OpenPaymentMethod() throws InterruptedException {
        PaymentMethodImplementation.openPaymentMethod();
        PaymentMethodImplementation.fullPayment();

       // driver.quit();

    }

  /*  @AfterMethod
    public void afterTest() throws InterruptedException {
        SeleniumBaseTest.driver.close();
    }*/
}
