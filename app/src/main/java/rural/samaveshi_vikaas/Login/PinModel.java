package rural.samaveshi_vikaas.Login;
//Created by Ajit Ranjan on    16/05/2023_time 04:23P
public class PinModel {

    private String email, pin;

    private String userName, mode, name;


    public PinModel(String email, String pin) {
        this.email = email;
        this.pin = pin;
    }

    public PinModel(String email, String pin, String userName, String mode, String name) {
        this.email = email;
        this.pin = pin;
        this.userName = userName;
        this.mode = mode;
        this.name = name;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getMode() {
        return mode;
    }

    public void setMode(String mode) {
        this.mode = mode;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPin() {
        return pin;
    }

    public void setPin(String pin) {
        this.pin = pin;
    }

}
