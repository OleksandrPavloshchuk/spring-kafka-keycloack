package tutorial.kafka.payments;

import tutorial.kafka.event.OrderEvent;

public interface PaymentService {
    void pay(OrderEvent orderEvent);
}
