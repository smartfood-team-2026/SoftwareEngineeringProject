package smartfood.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import smartfood.domain.Customer;
import smartfood.domain.ScheduledOrder;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ScheduledOrderMockitoTest {

    @Mock
    private DateTimeProvider dateTimeProvider;

    @Test
    void shouldAcceptFutureScheduledTime() {

        LocalDateTime currentTime =
                LocalDateTime.of(2026, 12, 11, 10, 0);

        when(dateTimeProvider.getCurrentDateTime())
                .thenReturn(currentTime);

        ScheduledOrderService service =
                new ScheduledOrderService(dateTimeProvider);

        Customer customer =
                new Customer("1", "Ahmed", "123456", "Nablus");

        ScheduledOrder order =
                new ScheduledOrder("O1", customer, "2026-12-11T11:00");

        assertTrue(service.isScheduledTimeInFuture(order));

        verify(dateTimeProvider, times(1)).getCurrentDateTime();
    }

    @Test
    void shouldRejectPastScheduledTime() {

        LocalDateTime currentTime =
                LocalDateTime.of(2026, 12, 11, 10, 0);

        when(dateTimeProvider.getCurrentDateTime())
                .thenReturn(currentTime);

        ScheduledOrderService service =
                new ScheduledOrderService(dateTimeProvider);

        Customer customer =
                new Customer("2", "Ali", "123456", "Nablus");

        ScheduledOrder order =
                new ScheduledOrder("O2", customer, "2026-12-11T09:00");

        assertFalse(service.isScheduledTimeInFuture(order));

        verify(dateTimeProvider, times(1)).getCurrentDateTime();
    }
}