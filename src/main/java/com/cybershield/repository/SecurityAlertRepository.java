package com.cybershield.repository;
import com.cybershield.model.SecurityAlert;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface SecurityAlertRepository extends JpaRepository<SecurityAlert, Long> {
    long countByStatus(String status);
    List<SecurityAlert> findTop20ByOrderByCreatedAtDesc();
}
