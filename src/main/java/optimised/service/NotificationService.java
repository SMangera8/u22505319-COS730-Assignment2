package optimised.service;

import shared.Counter;

public class NotificationService {

    public void notify(String decision) {
        Counter.incrementMethodCount();
        System.out.println("\nNotificationService notify(" + decision + ")");
        System.out.println("Notification sent: " + decision);
    }
}
