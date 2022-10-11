package activities.forget_password_activity;

import constants.UserData;

public class ForgetPasswordImplementation extends UserData {

    ForgetPasswordScenario forgetPasswordScenario;
    ForgetPasswordAssertion assertion;

    public ForgetPasswordImplementation(){
        forgetPasswordScenario = new ForgetPasswordScenario();
        assertion = new ForgetPasswordAssertion();
    }

    public void withoutEmail() throws InterruptedException {
        forgetPasswordScenario.clickOnResetPasswordBtn();
        Thread.sleep(1200);
        assertion.assertEamilField(assertion.exceptedEmailFieldError);

    }
    public void WithNotRegisteredEmail() throws InterruptedException {
        forgetPasswordScenario.clearAll();
        forgetPasswordScenario.enterFillEmail(getEmail());
        forgetPasswordScenario.clickOnResetPasswordBtn();
        Thread.sleep(1200);
        assertion.assertEamilField(assertion.exceptedEmailِNotValidError);

    }

    public void WithWrongEmailFormat() throws InterruptedException {
        forgetPasswordScenario.clearAll();
        forgetPasswordScenario.enterFillEmail("mahmoud@com");
        forgetPasswordScenario.clickOnResetPasswordBtn();
        Thread.sleep(1200);
        assertion.assertEamilField(assertion.exceptedEmailِNotValidError);

    }

    public void fillHappyScenario() throws InterruptedException {
        forgetPasswordScenario.clearAll();
        forgetPasswordScenario.enterFillEmail("mil1664835458783@mailinator.com");
        forgetPasswordScenario.clickOnResetPasswordBtn();
       // assertion.assertEamilField(assertion.exceptedEmailFieldSuccess);
        Thread.sleep(2200);
    }

    public void checkEmail() throws InterruptedException {
        forgetPasswordScenario.openEmail();
        Thread.sleep(2200);
        forgetPasswordScenario.openFirstEmail();
        forgetPasswordScenario.takeURL();
    }
//////////////////////////////////////

    public void emptyPasswordInResetPassword() throws InterruptedException {
        Thread.sleep(2200);
        forgetPasswordScenario.clickOnResetPassBtn();
        assertion.assertPasswordFieldInReset(assertion.exceptedPasswordFieldIsRequired);
        assertion.assertPasswordConfirmationFieldInReset(assertion.exceptedPasswordConfirmationFieldIsRequired);
    }

    public void passwordNotMatchingInResetPassword() throws InterruptedException {
        forgetPasswordScenario.enterFillPassword("123456789");
        forgetPasswordScenario.enterFillConfirmationPassword("123456");
        forgetPasswordScenario.clickOnResetPassBtn();
        Thread.sleep(2200);
        assertion.assertPasswordConfirmationFieldInReset(assertion.exceptedPasswordConfirmationFieldIsShouldMatch);
    }

    public void passwordLessThan6CharInResetPassword() throws InterruptedException {
        forgetPasswordScenario.clearAllInResetPassword();
        forgetPasswordScenario.enterFillPassword("12345");
        forgetPasswordScenario.enterFillConfirmationPassword("12345");
        forgetPasswordScenario.clickOnResetPassBtn();
        Thread.sleep(2200);
        assertion.assertPasswordFieldInReset(assertion.exceptedPasswordFieldAtleast6Characters);
    }

    public void happyScenarioInResetPassword() throws InterruptedException {
        forgetPasswordScenario.clearAllInResetPassword();
        forgetPasswordScenario.enterFillPassword("123456789aaa");
        forgetPasswordScenario.enterFillConfirmationPassword("123456789aaa");
        forgetPasswordScenario.clickOnResetPassBtn();
        Thread.sleep(2200);
    }

    public void loginAfterResetPasswordOldPassword() throws InterruptedException {
        forgetPasswordScenario.enterFillEmailAfterReset("mil1664835458783@mailinator.com");
        forgetPasswordScenario.enterFillPasswordAfterReset("123456789"); //fill old password
        forgetPasswordScenario.clickOnLoginBtnAfterReset();
        Thread.sleep(1200);
        assertion.assertEmailAndPasswordField(assertion.exceptedEmailِAndPasswordError);
        Thread.sleep(2200);
    }

   public void loginAfterResetPasswordNewPassword() throws InterruptedException {
        forgetPasswordScenario.clearPassword();
        forgetPasswordScenario.enterFillPasswordAfterReset("123456789aaa"); // fill same which in happyScenarioInResetPassword
        forgetPasswordScenario.clickOnLoginBtnAfterReset();
        Thread.sleep(3200);
    }
        ///////////////////////////////////

}
