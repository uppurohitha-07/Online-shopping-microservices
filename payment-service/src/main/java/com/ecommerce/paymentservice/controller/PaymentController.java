package com.ecommerce.paymentservice.controller;
import com.ecommerce.paymentservice.entity.Payment;
import com.ecommerce.paymentservice.repository.PaymentRepository;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;
@RestController @RequestMapping("/api/payments") @CrossOrigin
public class PaymentController {
 private final PaymentRepository repository;
 public PaymentController(PaymentRepository repository){this.repository=repository;}
 @PostMapping public Payment pay(@RequestBody Payment payment){
   if(payment.getOrderId()==null || payment.getAmount()==null || payment.getAmount().signum()<=0) throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Valid orderId and positive amount are required");
   payment.setStatus("SUCCESS"); if(payment.getMethod()==null || payment.getMethod().isBlank()) payment.setMethod("SIMULATED");
   return repository.save(payment);
 }
 @GetMapping public List<Payment> all(){return repository.findAll();}
 @GetMapping("/{id}") public Payment get(@PathVariable Long id){return repository.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Payment not found"));}
 @GetMapping("/order/{orderId}") public List<Payment> byOrder(@PathVariable Long orderId){return repository.findByOrderId(orderId);}
}