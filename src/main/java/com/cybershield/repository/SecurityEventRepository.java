package com.cybershield.repository;
import com.cybershield.model.SecurityEvent;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDateTime;
import java.util.List;
public interface SecurityEventRepository extends JpaRepository<SecurityEvent, Long> {
    long countBySeverity(String severity);
    long countByEventTypeAndEventTimeAfter(String eventType, LocalDateTime after);
    long countByStatus(String status);
    List<SecurityEvent> findTop12ByOrderByEventTimeDesc();
    long countByUsernameAndEventTypeAndEventTimeAfter(String username, String eventType, LocalDateTime after);
}
