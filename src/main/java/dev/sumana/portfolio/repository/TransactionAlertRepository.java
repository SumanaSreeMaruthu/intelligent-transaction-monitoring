package dev.sumana.portfolio.repository;
import java.util.List;
import dev.sumana.portfolio.entity.TransactionAlert;
import org.springframework.data.jpa.repository.JpaRepository;
public interface TransactionAlertRepository extends JpaRepository<TransactionAlert,Long> {
 List<TransactionAlert> findByTransactionIdOrderByCreatedAtDesc(Long transactionId);
}