package dev.sumana.portfolio.test;
import dev.sumana.portfolio.entity.TransactionAlert;
import dev.sumana.portfolio.repository.TransactionAlertRepository;
import dev.sumana.portfolio.service.TransactionAlertService;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.web.server.ResponseStatusException;
@ExtendWith(MockitoExtension.class)
class TransactionAlertServiceTest {
 @Mock TransactionAlertRepository repository;
 @InjectMocks TransactionAlertService service;
 @Test void listsRecordsForOwner(){
  when(repository.findByTransactionIdOrderByCreatedAtDesc(1L)).thenReturn(List.of());
  assertTrue(service.list(1L).isEmpty());
 }
 @Test void rejectsBlankDescription(){
  assertThrows(ResponseStatusException.class,()->service.create(1L," "));
  verifyNoInteractions(repository);
 }
 @Test void rejectsInvalidOwner(){
  assertThrows(ResponseStatusException.class,()->service.list(-1L));
 }
 @Test void rejectsUnknownRecord(){
  assertThrows(ResponseStatusException.class,()->service.resolve(999L));
 }
}