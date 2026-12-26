package com.ecommerce.orderservice.entity;
import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.time.LocalDateTime;
@Entity @Table(name="orders")
public class CustomerOrder {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @NotNull private Long userId; @NotNull private Long productId; @NotNull @Min(1) private Integer quantity;
 @NotNull private BigDecimal totalAmount;
 private String status="PLACED"; private LocalDateTime createdAt=LocalDateTime.now();
 public CustomerOrder(){}
 public Long getId(){return id;} public void setId(Long id){this.id=id;}
 public Long getUserId(){return userId;} public void setUserId(Long userId){this.userId=userId;}
 public Long getProductId(){return productId;} public void setProductId(Long productId){this.productId=productId;}
 public Integer getQuantity(){return quantity;} public void setQuantity(Integer quantity){this.quantity=quantity;}
 public BigDecimal getTotalAmount(){return totalAmount;} public void setTotalAmount(BigDecimal totalAmount){this.totalAmount=totalAmount;}
 public String getStatus(){return status;} public void setStatus(String status){this.status=status;}
 public LocalDateTime getCreatedAt(){return createdAt;}
}