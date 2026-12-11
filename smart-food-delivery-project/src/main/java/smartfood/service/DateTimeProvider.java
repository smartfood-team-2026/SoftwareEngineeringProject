package smartfood.service;

import java.time.LocalDateTime;

public interface DateTimeProvider {
    LocalDateTime getCurrentDateTime();
}