package original;

import shared.Counter;

public class NotificationService {

    public void notifyAcceptance() {
        Counter.incrementMethodCount();
        System.out.println("\nNotificationService notifyAcceptance()");
    }

    public void notifyRejection() {
        Counter.incrementMethodCount();
        System.out.println("\nNotificationService notifyRejection()");
    }

    public void notifyRevision() {
        Counter.incrementMethodCount();
        System.out.println("\nNotificationService notifyRevision()");
    }
}
