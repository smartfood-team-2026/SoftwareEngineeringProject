package smartfood.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class ScheduledOrderMockitoTest {

    @Mock
    private DateTimeProvider dateTimeProvider;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testMockedDateTime() {
        LocalDateTime fixedTime = LocalDateTime.of(2026, 10, 29, 14, 0);
        when(dateTimeProvider.getCurrentDateTime()).thenReturn(fixedTime);

        assertEquals(fixedTime, dateTimeProvider.getCurrentDateTime());
        verify(dateTimeProvider, times(1)).getCurrentDateTime();
    }
}