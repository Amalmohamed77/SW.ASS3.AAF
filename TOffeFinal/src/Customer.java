import java.util.*;
import java.util.Properties;
import java.util.Random;
import javax.mail.Authenticator;
import javax.mail.Message;
import javax.mail.MessagingException;
import javax.mail.PasswordAuthentication;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.Message.RecipientType;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;

public class Customer extends User {
    private String firstName;
    private String lastName;
    private Address address;
    private String email;
    private String phoneNumber;
    private List<Order> orders;
    private boolean isRegistered;
    private String otp;
    private boolean isAuthenticated;

    public Customer(String username, String password, String firstName, String lastName, Address address,
                    String email, String phoneNumber) {
        super(username, password, String.valueOf(address), phoneNumber);
        this.firstName = firstName;
        this.lastName = lastName;
        this.address = address;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.orders = new ArrayList<>();
    }

//    public Customer(String name, String email, String password, Address address) {
//        super();
//    }

    // Getters and Setters
    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public Address getAddress() {
        return address;
    }

    public void setAddress(Address address) {
        this.address = address;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public List<Order> getOrders() {
        return orders;
    }

    public void setOrders(List<Order> orders) {
        this.orders = orders;
    }

    public void addOrder(Order order) {
        this.orders.add(order);
    }

    public void removeOrder(Order order) {
        this.orders.remove(order);
    }

    public boolean register() {
        String to = this.email;
//        String subject = "OTP for user registration";
//        this.otp = generateOTP();
//        String message = "Dear " + this.username + ",\n\nYour OTP for user registration is: " + this.otp + "\n\nPlease do not share this OTP with anyone.\n\nThank you,\nThe Online Store Team";
//        sendEmail(to, subject, message);
        OTPMAIL o = new OTPMAIL();
        otp = o.sendTo(to);
        this.isRegistered = true;
        return true;
    }

    public boolean verifyOTP(String otp) {
        if (!this.isRegistered) {
            return false;
        } else if (otp.equals(this.otp)) {
            this.isAuthenticated = true;
            return true;
        } else {
            return false;
        }
    }

    public boolean login() {
        String to = this.email;
        String subject = "OTP for user login";
        this.otp = generateOTP();
        String message = "Dear " + this.getUsername() + ",\n\nYour OTP for user login is: " + this.otp + "\n\nPlease do not share this OTP with anyone.\n\nThank you,\nThe Online Store Team";
        sendEmail(to, subject, message);
        return true;

    }

    public boolean authenticate(String otp) {
        if (!this.isAuthenticated) {
            return false;
        }
        return this.isAuthenticated && otp.equals(this.otp);
    }

    private String generateOTP() {
        Random rand = new Random();
        String otp = "";
        for (int i = 0; i < 6; ++i) {
            otp = otp + rand.nextInt(10);
        }
        return otp;
    }

    private void sendEmail(String to, String subject, String message) {
        final String from = "freedom6103@gmail.com";
        final String password = "bdhnodmlesevkwmq";

        Properties props = new Properties();
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");
        props.put("mail.smtp.host", "smtp.gmail.com");
        props.put("mail.smtp.port", "587");

        Session session = Session.getInstance(props,
                new javax.mail.Authenticator() {
                    protected PasswordAuthentication getPasswordAuthentication() {
                        return new PasswordAuthentication(from, password);
                    }
                });

        try {
            Message msg = new MimeMessage(session);
            msg.setFrom(new InternetAddress(from));
            msg.setRecipients(Message.RecipientType.TO, InternetAddress.parse(to));
            msg.setSubject(subject);
            msg.setText(message);
            Transport.send(msg);
        } catch (MessagingException e) {
            throw new RuntimeException(e);
        }
    }



}
