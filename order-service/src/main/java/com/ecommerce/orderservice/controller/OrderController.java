package com.ecommerce.orderservice.controller;
import com.ecommerce.orderservice.entity.CustomerOrder;
import com.ecommerce.orderservice.repository.OrderRepository;
import com.ecommerce.orderservice.client.ProductClient;
import com.ecommerce.orderservice.client.UserClient;
import com.ecommerce.orderservice.dto.ProductResponse;
import feign.FeignException;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import java.math.BigDecimal;
import java.util.List;
@RestController @RequestMapping("/api/orders") @CrossOrigin
public class OrderController {
 private final OrderRepository repository;
 private final UserClient userClient;
 private final ProductClient productClient;
 public OrderController(OrderRepository repository, UserClient userClient, ProductClient productClient){
   this.repository=repository; this.userClient=userClient; this.productClient=productClient;
 }
 @PostMapping public CustomerOrder place(@Valid @RequestBody CustomerOrder order){
   try {
     userClient.getUser(order.getUserId());
     ProductResponse product=productClient.getProduct(order.getProductId());
     if(product.quantity()==null || product.quantity()<order.getQuantity())
       throw new ResponseStatusException(HttpStatus.CONFLICT,"Insufficient product stock");
     order.setTotalAmount(product.price().multiply(BigDecimal.valueOf(order.getQuantity())));
   } catch(FeignException.NotFound ex) {
     throw new ResponseStatusException(HttpStatus.NOT_FOUND,"User or product not found");
   } catch(FeignException ex) {
     throw new ResponseStatusException(HttpStatus.SERVICE_UNAVAILABLE,"Unable to validate user or product with the related service");
   }
   order.setStatus("PLACED");
   return repository.save(order);
 }
 @GetMapping public List<CustomerOrder> all(){return repository.findAll();}
 @GetMapping("/{id}") public CustomerOrder get(@PathVariable Long id){return repository.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Order not found"));}
 @GetMapping("/user/{userId}") public List<CustomerOrder> byUser(@PathVariable Long userId){return repository.findByUserId(userId);}
 @PutMapping("/{id}/status") public CustomerOrder status(@PathVariable Long id,@RequestParam String value){CustomerOrder o=get(id);o.setStatus(value.toUpperCase());return repository.save(o);}
}