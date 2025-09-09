package tutorial.kafka.notifications;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import tutorial.kafka.event.OrderEvent;

@Service
@Slf4j
public class NotificationServiceImpl implements NotificationService {
    @Override
    public void notify(OrderEvent orderEvent) {
        log.info("Notification service received order event: {}", orderEvent);
    }
}
