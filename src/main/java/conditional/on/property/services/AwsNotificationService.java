package conditional.on.property.services;

public class AwsNotificationService implements NotificationService {
    @Override
    public String sendMessage(String email) {
        return "Aws Message Sent To".concat(email);
    }
}
