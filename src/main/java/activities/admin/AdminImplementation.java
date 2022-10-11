package activities.admin;

import constants.UserData;

import java.awt.*;

public class AdminImplementation extends UserData {

    AdminScenario adminScenario;

    public AdminImplementation() {
        adminScenario = new AdminScenario();
    }

    public void openAdminLogin() throws InterruptedException {
        adminScenario.enterFillEmail("jd3-staging@genwin.io");
        adminScenario.enterFillPassword("000000");
        adminScenario.clickOnLoginBtn();
        Thread.sleep(18200);
    }

    public void openAddNewSong() {
        adminScenario.openNewSong();
    }

    public void startStep1() throws InterruptedException, AWTException {
        Thread.sleep(10000);
        adminScenario.uplodeImage();
        Thread.sleep(2000);
        adminScenario.enterFillNameProduct("test");
        adminScenario.enterFillSummaryProduct("summary");
        adminScenario.enterFillTagProduct("Drama");
        Thread.sleep(2000);
        adminScenario.clickOnNextBtn();
    }

}