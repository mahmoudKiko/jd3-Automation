package selenium.utility;

public class ElementXpath {

    //Register
    public static final String PASSWORD = "//div[3]/div/input";

    //CheckMail
    public static final String OPEN_MAIL = "//td[contains(.,'JD3-TV: Verify your account')]";
    public static final String OPEN_CLICK_HERE = "//a[contains(text(),'click here')]";

    //Login
    public static final String PASSWORD_LOGIN = "//div[2]/div/input";

    //Forgot
    public static final String FORGOT_PASSWORD = "//input";
    public static final String FIRST_EMAIL_FORGOT_PASSWORD = "//td[contains(.,'JD3-TV - Reset your password')]";



    //ResetPassword
    public static final String RESET_PASSWORD = "//input";
    public static final String CONFIRMATION_PASSWORD = "//div[2]/div/input";


    //Payment
    public static final String PROFILE = "(//a[contains(@href, '#')])[10]";
    public static final String ADD_NEW_CARD = "//a[contains(text(),'Add New Card +')]";
    public static final String NAME_PAYMENT_METHOD= "//input[@id='name']";
    public static final String ADDRESS= "//input[@id='address']";
    public static final String COUNTRY_EXPENDABLE_PAYMENT = "//select";
    public static final String STATE_EXPENDABLE_PAYMENT = "//input[@id='state']";
    public static final String STATE_EXPENDABLE_PAYMENT_CHOSSE = "//div[5]/div/select";//div[5]/div/select
    public static final String SAVE_BTN= "//span[contains(.,'Save')]";
    public static final String CITY_EXPENDABLE = "//input[@id='city']";
    public static final String ZIP_EXPENDABLE = "//input[@id='Postal_code']";



    //Admin

    public static final String EMAIL_LOGIN_ADMIN = "//input";
    public static final String PASSWORD_LOGIN_ADMIN = "//span[2]/div/input";
    public static final String PRODUCT_SUMMARY = "//textarea";
    public static final String UPLOADEIMAGE = "//label[contains(.,'No file chosen')]";



}
