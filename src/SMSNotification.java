public class SMSNotification implements NotificationService{
    @Override
    public void sendNotification(String message) {
        System.out.println("SMS notification");
        System.out.println("sending sms: "+message);
        System.out.println();
    }

    @Override
    public void SetDefaultPriority(String priority) {

    }
}
