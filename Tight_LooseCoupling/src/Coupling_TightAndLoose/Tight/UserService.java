package Coupling_TightAndLoose.Tight;

public class UserService {
    NotificationService notification = new NotificationService();

    public void notifyUser(String message){
        notification.send(message);
    }
}
