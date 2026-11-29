package dev.sumana.portfolio.entity;
import jakarta.persistence.*;
import java.time.Instant;
@Entity
@Table(name="transaction_alerts")
public class TransactionAlert {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(nullable=false) private Long transactionId;
 @Column(nullable=false,length=2000) private String reason;
 @Column(nullable=false,length=32) private String status;
 @Column(nullable=false) private Instant createdAt;
 protected TransactionAlert(){}
 public TransactionAlert(Long transactionId,String reason){this.transactionId=transactionId;this.reason=reason;this.status="OPEN";this.createdAt=Instant.now();}
 public Long getId(){return id;}
 public Long getTransactionId(){return transactionId;}
 public String getReason(){return reason;}
 public String getStatus(){return status;}
 public Instant getCreatedAt(){return createdAt;}
 public void resolve(){this.status="RESOLVED";}
}