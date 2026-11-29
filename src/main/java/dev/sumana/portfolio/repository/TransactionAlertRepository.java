package dev.sumana.portfolio.alert;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
public interface TransactionAlertRepository extends JpaRepository<TransactionAlert,Long> {
 List<TransactionAlert> findByTransactionIdOrderByCreatedAtDesc(Long transactionId);
}