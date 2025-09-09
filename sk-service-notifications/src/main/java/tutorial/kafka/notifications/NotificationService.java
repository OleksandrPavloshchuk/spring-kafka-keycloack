package tutorial.kafka.notifications;

import tutorial.kafka.event.OrderEvent;

public interface NotificationService {
    void notify(OrderEvent orderEvent);
}
