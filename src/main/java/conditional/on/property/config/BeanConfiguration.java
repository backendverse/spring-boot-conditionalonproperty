package conditional.on.property.config;

import conditional.on.property.services.AwsNotificationService;
import conditional.on.property.services.NotificationService;
import conditional.on.property.services.TwillioNotificationService;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class BeanConfiguration {

    @Bean
    @ConditionalOnProperty(value = "notification.service", havingValue = "twillio", matchIfMissing = true)
    public NotificationService twillioNotificationService() {
        return new TwillioNotificationService();
    }

    @Bean
    @ConditionalOnProperty(value = "notification.service", havingValue = "aws")
    public NotificationService awsNotificationService() {
        return new AwsNotificationService();
    }

}
