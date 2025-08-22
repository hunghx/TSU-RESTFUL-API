package com.example.api.controller;

import com.example.api.dto.request.CustomerDto;
import com.example.api.dto.response.DataResponse;
import com.example.api.entity.Customer;
import com.example.api.exception.NotFoundException;
import com.example.api.service.ICustomerService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/customers") // đường dẫn chung cho tất cả các api (method) của khách hàng
public class CustomerController {
    @Autowired
    private ICustomerService customerService;
    // api lấy về danh sách khách hàng
    @GetMapping
    public ResponseEntity<List<Customer>> getAllCustomers() {
        return new ResponseEntity<>(customerService.getCustomers(), HttpStatus.OK); // mã 200 (OK) thành công và có dữ liệu trả về
    }
    // api lấy theo id
    @GetMapping("/{id}")
    public ResponseEntity<Customer> getCustomer(@PathVariable Integer id) {
        return null;
    }
    //
    //    form data (multipartfile) sử dụng @ModelAttribute

    // api thêm mới
    @PostMapping
    public ResponseEntity<DataResponse<Customer>> createCustomer(@Valid @RequestBody CustomerDto customer) { // dùng ánh xạ dữ liệu dạng json gửi trong body của request vao đối tượng customer
        Customer newCustomer = customerService.addCustomer(customer);
//        DataResponse<Customer> response = new DataResponse<Customer>();
//        response.setData(newCustomer);
        DataResponse<Customer> response = DataResponse.<Customer>builder() // do @Builder tạo
                .success(true)
                .message("Customer added successfully")
                .data(newCustomer)
                .error(null)
                .timestamp(LocalDateTime.now())
                .build();
        return new ResponseEntity<>(response, HttpStatus.CREATED); // 201 (CREATED) : tạo mới thành công
    }

    // api cập nhât
    @PutMapping("/{id}")
    public ResponseEntity<Customer> updateCustomer(@PathVariable long id, @RequestBody Customer customer) {
        return null;
    }
    // api xóa
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteCustomer(@PathVariable long id) throws NotFoundException {
        customerService.deleteCustomer(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT); // 204(No-content) xóa thành công nhưng ko có nội dung trả vể
    }
}
