package model;
public class User {
    private final String userId;
    private String pin;
    private String email;
    private String phone;
    private final Account account;
    public User(String userId, String pin, String phone, String email,Account account){
        if(userId==null)throw new IllegalArgumentException("userId cannot be empty");
        if(pin==null)throw new IllegalArgumentException("pin cannot be empty");
        if(phone==null)throw new IllegalArgumentException("phone cannot be empty");
        if(email==null)throw new IllegalArgumentException("email cannot be empty");
        if(account==null)throw new IllegalArgumentException("account cannot be empty");
        if (!userId.matches("[a-zA-Z0-9]+"))throw new IllegalArgumentException("Invalid userId");
        if (!pin.matches("\\d{6}"))throw new IllegalArgumentException("Invalid PIN");
        if (!phone.matches("\\d{10}"))throw new IllegalArgumentException("Invalid phone number");
        if (!email.matches("[a-zA-Z0-9._]+@[a-zA-Z]+\\.[a-zA-Z]{2,}"))throw new IllegalArgumentException("Invalid email");
        this.userId = userId;
        this.pin = pin;
        this.phone = phone;
        this.email = email;
        this.account = account;
    }
    public String getPin(){
        return pin;
    }
    public boolean validatePin(String inputPin){
        if(pin.equals(inputPin))return true;
        return false;
    }
    public Account getAccount(){
        return account;
    }
    public String getUserId(){
        return userId;
    }
    public void updatePin(String newPin){
        pin = newPin;
    }
    public String getPhone(){
        return phone;
    }

    public String getEmail(){
        return email;
    }
    public void updateContact(String newPhone, String newEmail){
        phone = newPhone;
        email = newEmail;
    }
}
