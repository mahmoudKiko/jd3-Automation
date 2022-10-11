import activities.admin.AdminImplementation;
import org.testng.annotations.Test;
import selenium.base.SeleniumBaseTest;
import java.awt.*;
import java.net.MalformedURLException;

public class AdminTest extends SeleniumBaseTest {

    AdminImplementation adminImplementation;


   //@BeforeTest
    public void setUp() throws MalformedURLException {
        initSingleDriver();
        adminImplementation = new AdminImplementation();
    }

    @Test
    public void phase1openAdminLogin() throws InterruptedException, MalformedURLException {
        setUp();
        adminImplementation.openAdminLogin();
    }

    @Test
    public void phase2StartStep1() throws InterruptedException, AWTException {
        adminImplementation.openAddNewSong();
        adminImplementation.startStep1();
    }


}
