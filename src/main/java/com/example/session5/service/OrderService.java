package com.example.session5.service;

import com.example.session5.model.Order;
import com.example.session5.model.dto.OrderSummary;
import com.example.session5.model.dto.PaginationResponse;
import com.example.session5.repository.OrderRepository;
import org.aspectj.weaver.ast.Or;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    public  OrderService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }
    //bai 1: Khởi tạo Thực thể & Truy vấn Đơn hàng
    //Viết phương thức getOrdersByStatus(String status) gọi hàm từ Repository.
    public List<Order> getOrdersByStatus(String status) {
        return orderRepository.findByStatus(status);
    }

    //Viết phương thức getOrdersByCustomerName(String name) gọi hàm từ Repository.
    public List<Order> getOrdersByCustomerName(String name) {
        return orderRepository.findByCustomerNameContaining(name);
    }

    //bai 2: Sắp xếp danh sách Đơn hàng (Dynamic Sorting)
    public List<Order> getAllOrdersSorted(String field, String direction) {
        Sort sort;
        if (direction.equalsIgnoreCase("desc")) {
            sort = Sort.by(field).descending();
        } else  {
            sort = Sort.by(field).ascending();
        }
        return orderRepository.findAll(sort);
    }

    // bai 3: Phân trang danh sách Đơn hàng (Paging)
    public Page<Order> getOrdersPaged(int page, int size) {
        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("createdAt").descending()
        );
        return orderRepository.findAll(pageable);
    }

    // bai 4:  Truy vấn báo cáo VIP với @Query & JPQL
    public List<Order> getHighValueOrders() {
        return orderRepository.findHighValueOrdersThisMonth();
    }

    // bai 5: Tối ưu hóa dữ liệu với Class-based Projection & Custom Pagination

    public PaginationResponse findAllAndPagination(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<OrderSummary> orderPage = orderRepository.findAllAndPagination(pageable);
        PaginationResponse response = new PaginationResponse();

        response.setData(orderPage.getContent());
        response.setTotalElement(orderPage.getTotalElements());
        response.setTotalPage(orderPage.getTotalPages());
        response.setCurrentPage(orderPage.getNumber());
        return response;
    }

    // bai 6:
    public Page<OrderSummary> filterOrders(
            String status,
            BigDecimal minPrice,
            Pageable pageable
    ) {
        return orderRepository.filterOrders(status, minPrice, pageable);
    }
}
