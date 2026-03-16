package com.example.session5.model.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class PaginationResponse {
    // Tạo lớp PaginationResponse (package model.dto):
    //Thuộc tính: data (List<OrderSummary>), totalPage (int), totalElement (long), currentPage (int).
    private List<OrderSummary> data;
    private int totalPage;
    private long totalElement;
    private int currentPage;

}
