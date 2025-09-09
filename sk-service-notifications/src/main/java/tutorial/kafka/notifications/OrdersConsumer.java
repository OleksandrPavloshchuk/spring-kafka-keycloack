package tutorial.kafka.notifications;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;
import tutorial.kafka.event.OrderEvent;

@Service
@RequiredArgsConstructor
@Slf4j
public class OrdersConsumer {
    private final NotificationService notificationService;

    @KafkaListener(topics = "orders", groupId = "notifications")
    public void consumeOrderEvent(OrderEvent orderEvent) {
        log.info("Receive order event {}", orderEvent);
        notificationService.notify(orderEvent);
    }
}
