package conditional.on.property.services;

public class TwillioNotificationService implements NotificationService {
    @Override
    public String sendMessage(String email) {
        return "Twillio Message Sent To".concat(email);
    }
}
