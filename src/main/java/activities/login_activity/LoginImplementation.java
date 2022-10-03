package activities.login_activity;

import constants.UserData;

public class LoginImplementation extends UserData {

    LoginScenario loginScenario;
    LoginAssertion assertion;



    public LoginImplementation(){
        loginScenario = new LoginScenario();
        assertion = new LoginAssertion();
    }

    public void WithoutEmail()  throws InterruptedException{
        loginScenario.enterFillPassword("123456");
        loginScenario.clickOnLoginBtn();
        Thread.sleep(1200);
        assertion.assertEamilField(assertion.exceptedEmailFieldError);

    }

    public void WithoutPassword()  throws InterruptedException{
        loginScenario.clearAll();
        loginScenario.enterFillEmail("mahmoud@rytalo.com");
        loginScenario.clickOnLoginBtn();
        Thread.sleep(1200);
        assertion.assertPasswordField(assertion.exceptedPasswordFieldError);

    }

    public void WithNotRegisteredEmail() throws InterruptedException {
        loginScenario.clearAll();
        loginScenario.enterFillEmail(getEmail());
        loginScenario.enterFillPassword("123456");
        loginScenario.clickOnLoginBtn();
        Thread.sleep(1200);
        assertion.assertEmailAndPasswordField(assertion.exceptedEmailِAndPasswordError);

    }

    public void WithWrongPassword()  throws InterruptedException{
        loginScenario.clearAll();
        loginScenario.enterFillEmail("mahmoud@rytalo.com");
        loginScenario.enterFillPassword("1234567");
        loginScenario.clickOnLoginBtn();
        Thread.sleep(1200);
        assertion.assertEmailAndPasswordField(assertion.exceptedEmailِAndPasswordError);

    }

    public void WithWrongEmailFormat() throws InterruptedException {
        loginScenario.clearAll();
        loginScenario.enterFillEmail("mahmoud@com");
        loginScenario.enterFillPassword("kikoahly74");
        loginScenario.clickOnLoginBtn();
        Thread.sleep(1200);
        assertion.assertEamilField(assertion.exceptedEmailFieldError);

    }

    public void WithWrongPasswordLength()  throws InterruptedException{
        loginScenario.clearAll();
        loginScenario.enterFillEmail("mahmoud@rytalo.com");
        loginScenario.enterFillPassword("123");
        loginScenario.clickOnLoginBtn();
        Thread.sleep(1200);
        assertion.assertPasswordField(assertion.exceptedPasswordLessThan6Characters);

    }

    public void fillHappyScenario() throws InterruptedException {
        loginScenario.clearAll();
        loginScenario.enterFillEmail("mahmoud@rytalo.com");
        loginScenario.enterFillPassword("kikoahly74");
        loginScenario.clickOnLoginBtn();
        Thread.sleep(2200);
        assertion.assertEamilField(assertion.exceptedEmailFieldSuccess);
        assertion.assertPasswordField(assertion.exceptedPasswordFieldSuccess);

    }


    }