package com.ecommerce.orderservice.controller;
import com.ecommerce.orderservice.entity.CustomerOrder;
import com.ecommerce.orderservice.repository.OrderRepository;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;
@RestController @RequestMapping("/api/orders") @CrossOrigin
public class OrderController {
 private final OrderRepository repository;
 public OrderController(OrderRepository repository){this.repository=repository;}
 @PostMapping public CustomerOrder place(@Valid @RequestBody CustomerOrder order){order.setStatus("PLACED");return repository.save(order);}
 @GetMapping public List<CustomerOrder> all(){return repository.findAll();}
 @GetMapping("/{id}") public CustomerOrder get(@PathVariable Long id){return repository.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Order not found"));}
 @GetMapping("/user/{userId}") public List<CustomerOrder> byUser(@PathVariable Long userId){return repository.findByUserId(userId);}
 @PutMapping("/{id}/status") public CustomerOrder status(@PathVariable Long id,@RequestParam String value){CustomerOrder o=get(id);o.setStatus(value.toUpperCase());return repository.save(o);}
}