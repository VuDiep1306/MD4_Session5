package com.example.session5.model.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class OrderSummary {
    private String orderCode;
    private String customerName;
    private Double totalPrice;

    // 1. Tạo lớp DTO OrderSummary (package model.dto):
    //Thuộc tính: orderCode (String), customerName (String), totalPrice (Double).
    //Bắt buộc: Tạo Constructor có đầy đủ 3 tham số trên và một Constructor không tham số.

}
