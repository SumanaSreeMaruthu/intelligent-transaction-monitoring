package dev.sumana.portfolio.controller;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.util.List;
import dev.sumana.portfolio.entity.TransactionAlert;
import dev.sumana.portfolio.service.TransactionAlertService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
@RestController
@RequestMapping("/api/v1/transaction-alerts")
public class TransactionAlertController {
 public record CreateRequest(@NotBlank @Size(max=2000) String reason){}
 private final TransactionAlertService service;
 public TransactionAlertController(TransactionAlertService service){this.service=service;}
 @GetMapping("/owner/{transactionId}")
 public List<TransactionAlert> list(@PathVariable Long transactionId){return service.list(transactionId);}
 @PostMapping("/owner/{transactionId}")
 @ResponseStatus(HttpStatus.CREATED)
 public TransactionAlert create(@PathVariable Long transactionId,@Valid @RequestBody CreateRequest request){return service.create(transactionId,request.reason());}
 @PatchMapping("/{id}/resolve")
 public TransactionAlert resolve(@PathVariable Long id){return service.resolve(id);}
}