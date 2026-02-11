//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        String testMessage ="update available";
        String pushMessage ="new alert";

        NotificationService emailService = new EmailNotification();
        emailService.sendNotification(testMessage);

        NotificationService smsService = new SMSNotification();
        smsService.sendNotification(testMessage);
        NotificationService pushService = new PushNotification("12");
        pushService.SetDefaultPriority("high");
        pushService.sendNotification(pushMessage);
    }
}