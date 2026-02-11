public class EmailNotification implements NotificationService{
    @Override
    public void sendNotification(String message) {
        System.out.println("Email notification");
        System.out.println("sending Email: "+message);
        System.out.println();
    }

    @Override
    public void SetDefaultPriority(String priority) {

    }
}
