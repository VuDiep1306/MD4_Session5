package com.example.session5.controller;

import com.example.session5.model.Order;
import com.example.session5.model.dto.OrderSummary;
import com.example.session5.model.dto.PaginationResponse;
import com.example.session5.service.OrderService;
import org.aspectj.weaver.ast.Or;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/v1/orders")
public class OrderController {
    private final OrderService orderService;
    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @GetMapping("/searchStatus")
    public List<Order> searchByStatus(@RequestParam String status) {
       return orderService.getOrdersByStatus(status);
    }

    @GetMapping("/searchByCustomer")
    public List<Order> serachByCustomer(@RequestParam String customerName) {
        return orderService.getOrdersByCustomerName(customerName);
    }

    @GetMapping("/sort")
    public List<Order> sortOrders (
            @RequestParam String sortBy,
            @RequestParam String dir
    ) {
        return orderService.getAllOrdersSorted(sortBy, dir);
    }

    @GetMapping("/paging")
    public Page<Order> getOrdersPaging (
            @RequestParam int page,
            @RequestParam int size
    ) {
        return orderService.getOrdersPaged(page, size);
    }

    @GetMapping("/high-value")
    public List<Order> getHighValueOrders (){
        return orderService.getHighValueOrders();
    }

    @GetMapping("/findAllAndSearch")
    public PaginationResponse findAllAndPagination (
            @RequestParam int page,
            @RequestParam int size
    ) {
        return orderService.findAllAndPagination(page, size);
    }

    @GetMapping("/filter")
    public Page<OrderSummary> filterOrders (
            @RequestParam(required = false) String status,
            @RequestParam(required = false)BigDecimal minPrice,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            @RequestParam(defaultValue = "createdAt, desc") String[] sort
            ) {
        Sort.Direction direction =
                sort[1].equalsIgnoreCase("desc") ?
                        Sort.Direction.DESC :
                        Sort.Direction.ASC;
        Pageable pageable = PageRequest.of (
                page, size, Sort.by(direction, sort[0])
        );
        return orderService.filterOrders(status, minPrice, pageable);
    }
}
