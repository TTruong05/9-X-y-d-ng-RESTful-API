package com.example.bai09_RESTful_API.controller;

import com.example.bai09_RESTful_API.model.Employee;
import com.example.bai09_RESTful_API.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

/**
 * REST Controller cho quản lý nhân viên
 * Cung cấp các API endpoint để truy vấn và thao tác dữ liệu nhân viên
 */
@RestController
@RequestMapping("/api/v1")
public class EmployeeApiController {
    
    @Autowired
    private EmployeeService employeeService;
    
    /**
     * API GET: Lấy danh sách toàn bộ nhân viên
     * Endpoint: GET /api/v1/employees
     * Trả về: Danh sách nhân viên dưới dạng JSON
     */
    @GetMapping("/employees")
    public ResponseEntity<List<Employee>> getAllEmployees() {
        List<Employee> employees = employeeService.getAllEmployees();
        return ResponseEntity.ok(employees);
    }
    
    /**
     * API GET: Lấy chi tiết một nhân viên theo ID
     * Endpoint: GET /api/v1/employees/{id}
     * Trả về: Thông tin chi tiết nhân viên dưới dạng JSON
     */
    @GetMapping("/employees/{id}")
    public ResponseEntity<?> getEmployeeById(@PathVariable Long id) {
        Optional<Employee> employee = employeeService.getEmployeeById(id);
        
        if (employee.isPresent()) {
            return ResponseEntity.ok(employee.get());
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Không tìm thấy nhân viên với ID: " + id);
        }
    }
    
    /**
     * API POST: Thêm mới nhân viên
     * Endpoint: POST /api/v1/employees
     * Body: JSON chứa thông tin nhân viên mới
     */
    @PostMapping("/employees")
    public ResponseEntity<Employee> createEmployee(@RequestBody Employee employee) {
        Employee savedEmployee = employeeService.createEmployee(employee);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedEmployee);
    }
    
    /**
     * API PUT: Cập nhật thông tin nhân viên
     * Endpoint: PUT /api/v1/employees/{id}
     * Body: JSON chứa thông tin nhân viên cần cập nhật
     */
    @PutMapping("/employees/{id}")
    public ResponseEntity<?> updateEmployee(@PathVariable Long id, @RequestBody Employee employee) {
        try {
            Employee updatedEmployee = employeeService.updateEmployee(id, employee);
            return ResponseEntity.ok(updatedEmployee);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(e.getMessage());
        }
    }
    
    /**
     * API DELETE: Xóa nhân viên
     * Endpoint: DELETE /api/v1/employees/{id}
     */
    @DeleteMapping("/employees/{id}")
    public ResponseEntity<?> deleteEmployee(@PathVariable Long id) {
        try {
            employeeService.deleteEmployee(id);
            return ResponseEntity.ok("Đã xóa nhân viên thành công!");
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(e.getMessage());
        }
    }
}
