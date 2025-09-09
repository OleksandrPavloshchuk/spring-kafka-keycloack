package tutorial.kafka.orders;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import tutorial.kafka.event.OrderEvent;

@RestController
@RequestMapping("/order")
@RequiredArgsConstructor
@Slf4j
public class OrderController {

    @Value("${app.kafka-topic}")
    private String kafkaTopic;

    private final KafkaTemplate<String, OrderEvent> kafkaTemplate;

    @PreAuthorize("hasRole('user')")
    @PostMapping
    public OrderEvent createOrder(@RequestBody OrderEvent orderEvent) {
        log.info("Received order event {}", orderEvent);
        log.info("Kafka topic: {}", kafkaTopic);
        kafkaTemplate.send(kafkaTopic, orderEvent);
        // TODO create some info event "order created"
        return orderEvent;
    }
}
