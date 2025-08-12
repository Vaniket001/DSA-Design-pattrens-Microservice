package com.solidprinciples.dip.bad;

public class NotificationService {

    // Direct dependency on the concrete class EmailService.
    private EmailService emailService; // This violates DIP as the high-level module depends on the low-level module.

    // Direct dependency on the concrete class SMSService.
    private SMSService smsService; // This also violates DIP for the same reason as above.

    public NotificationService() {
        // Instantiating concrete classes directly within the constructor.
        // Violation: The high-level module (NotificationService) is not abstracted from low-level modules (EmailService and SMSService).
        // Any changes to these low-level modules will require changes in this constructor, reducing flexibility.
        this.emailService = new EmailService(); 
        this.smsService = new SMSService(); 
    }

    public void notifyByEmail(String msg) {
        // Directly using the concrete EmailService implementation.
        // Violation: If you want to replace EmailService with another service (e.g., PushNotificationService), 
        // you must modify this method, violating the Open-Closed Principle as well.
        emailService.sendEmail(msg); 
    }

    public void notifyBySMS(String msg) {
        // Directly using the concrete SMSService implementation.
        // Violation: Similar to notifyByEmail, this method depends on SMSService directly, making the code less adaptable.
        smsService.sendSMS(msg); 
    }
}
