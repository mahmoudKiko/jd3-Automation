package constants;

import java.io.File;
import java.util.Random;

public class UserData {

    private String emailId;
    private String firstName;
    private String email;
    private String imgPath;

    public UserData(){
        setFirstName(getString());
        setEmailId("mil"+System.currentTimeMillis());
        setEmail(getEmailId()+"@mailinator.com");
        File f = new File("test.png");
        setImgPath(f.getAbsolutePath());
    }



    public String getImgPath() {
        return imgPath;
    }

    public void setImgPath(String imgPath) {
        this.imgPath = imgPath;
    }

    public String getFirstName() {
        return firstName;
    }
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }


    public String getEmailId() {
        return emailId;
    }
    public void setEmailId(String emailId) {
        this.emailId = emailId;
    }


    protected String getString() {
        String SALTCHARS = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        StringBuilder salt = new StringBuilder();
        Random rnd = new Random();
        while (salt.length() < 5) { // length of the random string.
            int index = (int) (rnd.nextFloat() * SALTCHARS.length());
            salt.append(SALTCHARS.charAt(index));
        }
        return salt.toString();

    }

}