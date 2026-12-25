package com.ecommerce.paymentservice.entity;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
@Entity @Table(name="payments")
public class Payment {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 private Long orderId; private BigDecimal amount; private String status; private String method; private LocalDateTime createdAt=LocalDateTime.now();
 public Payment(){}
 public Long getId(){return id;} public Long getOrderId(){return orderId;} public void setOrderId(Long v){orderId=v;}
 public BigDecimal getAmount(){return amount;} public void setAmount(BigDecimal v){amount=v;}
 public String getStatus(){return status;} public void setStatus(String v){status=v;}
 public String getMethod(){return method;} public void setMethod(String v){method=v;}
 public LocalDateTime getCreatedAt(){return createdAt;}
}