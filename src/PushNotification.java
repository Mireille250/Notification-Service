public class PushNotification implements NotificationService{
    private String deviceId;
    private String priority;
    public PushNotification(String deviceId){
        this.deviceId = deviceId;
    }
    @Override
    public void sendNotification(String message) {
        System.out.println("Push Notification");
        System.out.println("sending push notification to device Id: "+ deviceId);
        System.out.println("priority: "+priority);
        System.out.println("message: "+message);
        System.out.println();

    }
    @Override
    public void SetDefaultPriority(String priority){
        this.priority = priority;
    }
}
