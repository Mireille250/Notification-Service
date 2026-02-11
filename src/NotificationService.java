public interface NotificationService {
    void sendNotification(String message);
    default void setDefault(String priority){

    }

    void SetDefaultPriority(String priority);
}
