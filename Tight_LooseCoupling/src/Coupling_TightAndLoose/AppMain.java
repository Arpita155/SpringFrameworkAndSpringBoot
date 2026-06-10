package Coupling_TightAndLoose;

import Coupling_TightAndLoose.Loose.NotificationService;
import Coupling_TightAndLoose.Tight.UserService;
import Coupling_TightAndLoose.Loose.EmailNotificationService;

public class AppMain {
    public static void main(String[] args) {

        // Tight
        UserService userservice = new UserService();
        userservice.notifyUser("Order placed!");

        // Loose
        NotificationService emailService = new EmailNotificationService();
        Coupling_TightAndLoose.Loose.UserService userserviceloose = new Coupling_TightAndLoose.Loose.UserService(emailService);
        userserviceloose.notifyUser("Order processed.");
    }
}
