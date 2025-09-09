package tutorial.kafka.event;

public record OrderEvent(String orderId) {

    @Override
    public String toString() {
        return "order(" + orderId + ")";
    }
}
