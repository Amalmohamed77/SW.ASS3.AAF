
import java.util.*;
import javax.mail.*;
import javax.mail.internet.*;

/**
 * The type User.
 */
public class User {
    private String username;
    private String password;
    //private String email;
    private String phone;
//    private boolean isRegistered;
//    private String otp;
//    private boolean isAuthenticated;

    /**
     * Instantiates a new User.
     *
     * @param username the username
     * @param password the password
     * @param email    the email
     * @param phone    the phone
     */
    public User(String username, String password, String email, String phone) {
        this.username = username;
        this.password = password;
        //this.email = email;
        this.phone = phone;
        //this.isRegistered = false;
        //this.isAuthenticated = false;
    }

    /**
     * Gets username.
     *
     * @return the username
     */
    public String getUsername() {
        return this.username;
    }

    /**
     * Gets password.
     *
     * @return the password
     */
    public String getPassword() {
        return this.password;
    }

//    public String getEmail() {
//        return this.email;
//    }

    /**
     * Gets phone.
     *
     * @return the phone
     */
    public String getPhone() {
        return this.phone;
    }

    /**
     * Sets username.
     *
     * @param username the username
     */
    public void setUsername(String username) {
        this.username = username;
    }

    /**
     * Sets password.
     *
     * @param password the password
     */
    public void setPassword(String password) {
        this.password = password;
    }

//    public void setEmail(String email) {
//        this.email = email;
//    }

    /**
     * Sets phone.
     *
     * @param phone the phone
     */
    public void setPhone(String phone) {
        this.phone = phone;
    }

//    public boolean register() {
//        // TODO: Implement the logic to send OTP to user's registered email
//        String to = this.email;
//        String subject = "OTP for user registration";
//        this.otp = generateOTP();
//        String message = "Dear " + this.username + ",\n\nYour OTP for user registration is: " + this.otp + "\n\nPlease do not share this OTP with anyone.\n\nThank you,\nThe Online Store Team";
//        sendEmail(to, subject, message);
//        this.isRegistered = true;
//        return true;
//    }
//
//    public boolean verifyOTP(String otp) {
//        if (!this.isRegistered) {
//            return false;
//        }
//        if (otp.equals(this.otp)) {
//            this.isAuthenticated = true;
//            return true;
//        }
//        return false;
//    }
//
//    public boolean login() {
//        // TODO: Implement the logic to send OTP to user's registered email
//        String to = this.email;
//        String subject = "OTP for user login";
//        this.otp = generateOTP();
//        String message = "Dear " + this.username + ",\n\nYour OTP for user login is: " + this.otp + "\n\nPlease do not share this OTP with anyone.\n\nThank you,\nThe Online Store Team";
//        sendEmail(to, subject, message);
//        return true;
//    }
//
//    public boolean authenticate(String otp) {
//        if (!this.isAuthenticated) {
//            return false;
//        }
//        return otp.equals(this.otp);
//    }
//
//    private String generateOTP() {
//        // TODO: Implement the logic to generate an OTP
//        Random rand = new Random();
//        String otp = "";
//        for (int i = 0; i < 6; i++) {
//            otp += rand.nextInt(10);
//        }
//        return otp;
//    }
//
//    private void sendEmail(String to, String subject, String message) {
//        final String from = "freedom6103@gmail.com";
//        final String password = "bdhnodmlesevkwmq";
//
//        Properties props = new Properties();
//        props.put("mail.smtp.auth", "true");
//        props.put("mail.smtp.starttls.enable", "true");
//        props.put("mail.smtp.host", "smtp.gmail.com");
//        props.put("mail.smtp.port", "587");
//
//        Session session = Session.getInstance(props,
//                new javax.mail.Authenticator() {
//                    protected PasswordAuthentication getPasswordAuthentication() {
//                        return new PasswordAuthentication(from, password);
//                    }
//                });
//
//        try {
//            Message msg = new MimeMessage(session);
//            msg.setFrom(new InternetAddress(from));
//            msg.setRecipients(Message.RecipientType.TO, InternetAddress.parse(to));
//            msg.setSubject(subject);
//            msg.setText(message);
//            Transport.send(msg);
//        } catch (MessagingException e) {
//            throw new RuntimeException(e);
//        }
//    }
}
