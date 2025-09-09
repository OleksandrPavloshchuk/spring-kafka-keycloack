package tutorial.kafka.payments;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import tutorial.kafka.event.OrderEvent;

@Service
@Slf4j
public class PaymentServiceImpl implements PaymentService {
    @Override
    public void pay(OrderEvent orderEvent) {
        log.info("Payment service received order event: {}", orderEvent);
    }
}
