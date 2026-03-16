package com.example.session5.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "orders")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Order {

    //Tạo class Order với các Annotation: @Entity, @Table(name = "orders").
    //Các thuộc tính: Long id, String orderCode, String customerName,
    // Double totalPrice, String status, LocalDateTime createdAt.
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String orderCode;

    private String customerName;

    private Double totalPrice;

    private String status;

    private LocalDateTime createdAt;
}
