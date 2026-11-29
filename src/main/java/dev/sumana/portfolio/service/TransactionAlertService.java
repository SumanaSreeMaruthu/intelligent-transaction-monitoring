package dev.sumana.portfolio.service;
import java.util.List;
import dev.sumana.portfolio.entity.TransactionAlert;
import dev.sumana.portfolio.repository.TransactionAlertRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
@Service
public class TransactionAlertService {
 private final TransactionAlertRepository repository;
 public TransactionAlertService(TransactionAlertRepository repository){this.repository=repository;}
 @Transactional(readOnly=true)
 public List<TransactionAlert> list(Long transactionId){validateId(transactionId);return repository.findByTransactionIdOrderByCreatedAtDesc(transactionId);}
 @Transactional
 public TransactionAlert create(Long transactionId,String reason){validateId(transactionId);if(reason==null||reason.isBlank()||reason.length()>2000)throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Transaction alert text must be 1-2000 characters");return repository.save(new TransactionAlert(transactionId,reason.trim()));}
 @Transactional
 public TransactionAlert resolve(Long id){validateId(id);TransactionAlert record=repository.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Transaction alert not found"));record.resolve();return repository.save(record);}
 private void validateId(Long id){if(id==null||id<=0)throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Invalid identifier");}
}