package activities.payment;

import constants.UserData;

public class PaymentMethodImplementation extends UserData {
    PaymentMethodScenario paymentMethodScenario;
    PaymentAssertion paymentAssertion;

    public PaymentMethodImplementation() {
        paymentMethodScenario = new PaymentMethodScenario();
        paymentAssertion = new PaymentAssertion();
    }

    public void openPaymentMethod() throws InterruptedException{
        Thread.sleep(3200);
        paymentMethodScenario.clickOnProfile();
        paymentMethodScenario.clickOnPaymentMethod();
    }

    public void fullPayment() throws InterruptedException {
        Thread.sleep(3200);
        try {
            paymentMethodScenario.clickOnAddNewCard();
            Payment();
        } catch (Exception ex) {
            Payment();
        }
    }

    public void Payment() throws InterruptedException {
        paymentMethodScenario.enterUserName("mahmoud mohamed");
        paymentMethodScenario.enterCardNumber("4030000010001234");
        paymentMethodScenario.enterCardDate("11/24");
        paymentMethodScenario.enterCvv("123");
        paymentMethodScenario.enterAddress("Canada");
        paymentMethodScenario.enterCountry("Canada"); //Canada //United States //EGYPT
        paymentMethodScenario.enterCity("Toronto");
        paymentMethodScenario.enterZip("123");
        paymentMethodScenario.enterState("Ontario");//Ontario //Manitoba //Alabama
        paymentMethodScenario.clickOnSubmit();
/*
        paymentAssertion.assertFullNameField(paymentAssertion.exceptedNameFieldSuccess);
        paymentAssertion.assertCardNumber(paymentAssertion.exceptedCardNumberFieldSuccess);
        paymentAssertion.assertDate(paymentAssertion.exceptedDateFieldSuccess);
        paymentAssertion.assertCvv(paymentAssertion.exceptedCvvFieldSuccess);
        paymentAssertion.assertAddress(paymentAssertion.exceptedAddressFieldSuccess);
        //  paymentAssertion.assertState(paymentAssertion.exceptedStateFieldSuccess);
        paymentAssertion.assertCity(paymentAssertion.exceptedCityFieldSuccess);
        paymentAssertion.assertPostal(paymentAssertion.exceptedPostalFieldSuccess);*/
    }
}
