package Coupling_TightAndLoose.Loose;

public class UserService {
    NotificationService notification ;

    public UserService(NotificationService notification) {
        this.notification = notification;
    }

    public void notifyUser(String message){
        notification.send(message);
    }
}
