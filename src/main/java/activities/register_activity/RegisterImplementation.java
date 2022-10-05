package activities.register_activity;

import constants.UserData;

public class RegisterImplementation extends UserData {

    RegisterScenario registerScenario;
    RegisterAssertion assertion;



    public RegisterImplementation(){
        registerScenario = new RegisterScenario();
        assertion = new RegisterAssertion();
    }


    public void withoutFullName() throws InterruptedException {

        registerScenario.enterFillEmail(getEmail());
        registerScenario.enterFillPassword("123456");
        registerScenario.clickOnCreateAccount();
        assertion.assertFullNameField(assertion.exceptedNameFieldError);
        Thread.sleep(3000);
    }

    public void withoutEmail() throws InterruptedException {
        registerScenario.clearAll();
        registerScenario.enterFillUserName(getFirstName() + "123 kiko");
        registerScenario.enterFillPassword("123456");
        registerScenario.clickOnCreateAccount();
        Thread.sleep(1200);
        assertion.assertEamilField(assertion.exceptedEmailFieldError);
    }

    public void onlyFillName() throws InterruptedException {
        registerScenario.clearAll();
        registerScenario.enterFillUserName(getFirstName() + "123 kiko");
        registerScenario.clickOnCreateAccount();
        assertion.assertEamilField(assertion.exceptedEmailFieldError);
        assertion.assertPasswordField(assertion.exceptedPasswordFieldError);
        Thread.sleep(1200);
    }

    public void invalidEmailFormat() throws InterruptedException {
        registerScenario.clearAll();
        registerScenario.enterFillUserName(getFirstName() + "123 kiko");
        registerScenario.enterFillEmail("mahmoud.com");
        registerScenario.enterFillPassword("123456");
        registerScenario.clickOnCreateAccount();
        assertion.assertEamilField(assertion.exceptedEmailFieldError);
        Thread.sleep(1200);

    }

    public void previouslyRegisteredEmail() throws InterruptedException {
        registerScenario.clearAll();
        registerScenario.enterFillUserName(getFirstName() + "123 kiko");
        registerScenario.enterFillEmail("mahmoud@rytalo.com");
        registerScenario.enterFillPassword("123456");
        Thread.sleep(1200);
        registerScenario.clickOnCreateAccount();
        assertion.assertEamilAlreadyExists(assertion.exceptedEmailAlreadyExistsError);
        Thread.sleep(1200);
    }


    public void PaawordLessThan6Char() throws InterruptedException {
        registerScenario.clearAll();
        registerScenario.enterFillUserName(getFirstName() + "123 kiko");
        registerScenario.enterFillEmail(getEmail());
        registerScenario.enterFillPassword("1234");
        registerScenario.clickOnCreateAccount();
        assertion.assertPasswordField(assertion.exceptedPasswordLessThan6Characters);
        Thread.sleep(1200);

    }

    public void fillHappyScenario() throws InterruptedException {
        registerScenario.clearAll();

        registerScenario.enterFillUserName(getFirstName() + "123 kiko");
        registerScenario.enterFillEmail(getEmail());
        registerScenario.enterFillPassword("123456789");
        Thread.sleep(1200);
        registerScenario.clickOnCreateAccount();
        Thread.sleep(1200);


        assertion.assertFullNameField(assertion.exceptedNameFieldSuccess);
        assertion.assertEamilField(assertion.exceptedEmailFieldSuccess);
        assertion.assertPasswordField(assertion.exceptedPasswordFieldSuccess);


    }
    public void verifyEmail() throws InterruptedException {
        Thread.sleep(4200);
        registerScenario.clickOnEmail();
        Thread.sleep(1200);
        registerScenario.clickOnClickHere();
        Thread.sleep(2000);

    }
}