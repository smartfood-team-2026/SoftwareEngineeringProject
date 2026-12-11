package smartfood.service;

import java.time.LocalDateTime;
import smartfood.domain.ScheduledOrder;

public class ScheduledOrderService {

    private final DateTimeProvider dateTimeProvider;

    public ScheduledOrderService(DateTimeProvider dateTimeProvider) {
        if (dateTimeProvider == null) {
            throw new IllegalArgumentException("DateTimeProvider cannot be null");
        }
        this.dateTimeProvider = dateTimeProvider;
    }

    public boolean isScheduledTimeInFuture(ScheduledOrder order) {
        if (order == null) {
            throw new IllegalArgumentException("Scheduled order cannot be null");
        }

        LocalDateTime scheduledTime =
                LocalDateTime.parse(order.getScheduledTime());

        return scheduledTime.isAfter(dateTimeProvider.getCurrentDateTime());
    }
}