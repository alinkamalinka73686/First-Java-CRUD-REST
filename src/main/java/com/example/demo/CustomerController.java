package com.example.demo;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {

    private final CustomerRepository repository;

    public CustomerController(CustomerRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Customer> getAll(@RequestParam(required = false) String name) {
        if (name == null || name.isBlank()) {
            return repository.findAll();
        }
        String q = name.toLowerCase();
        return repository.findAll().stream()
                .filter(c -> contains(c.getFirstName(), q) || contains(c.getLastName(), q))
                .toList();
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable Long id) {
        return repository.findById(id)
                .<ResponseEntity<?>>map(ResponseEntity::ok)
                .orElseGet(() -> notFound(id));
    }

    @PostMapping
    public ResponseEntity<?> create(@RequestBody Customer customer) {
        String error = validate(customer);
        if (error != null) {
            return badRequest(error);
        }
        Customer fresh = new Customer(customer.getFirstName(), customer.getLastName());
        fresh.setEmail(customer.getEmail());
        Customer saved = repository.save(fresh);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody Customer customer) {
        String error = validate(customer);
        if (error != null) {
            return badRequest(error);
        }
        return repository.findById(id)
                .<ResponseEntity<?>>map(existing -> {
                    existing.setFirstName(customer.getFirstName());
                    existing.setLastName(customer.getLastName());
                    existing.setEmail(customer.getEmail());
                    return ResponseEntity.ok(repository.save(existing));
                })
                .orElseGet(() -> notFound(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        if (!repository.existsById(id)) {
            return notFound(id);
        }
        repository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/statistics")
    public Map<String, Object> statistics() {
        return Map.of(
                "totalCustomers", repository.count(),
                "contributorStudentId", "73795");
    }

    private boolean contains(String value, String query) {
        return value != null && value.toLowerCase().contains(query);
    }

    private String validate(Customer c) {
        if (c == null) return "Request body is required";
        if (isBlank(c.getFirstName())) return "firstName must not be blank";
        if (isBlank(c.getLastName())) return "lastName must not be blank";
        if (isBlank(c.getEmail()) || !c.getEmail().contains("@")) return "email must be a valid email address";
        return null;
    }

    private boolean isBlank(String s) {
        return s == null || s.isBlank();
    }

    private ResponseEntity<Map<String, Object>> notFound(Long id) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(errorBody(404, "Customer with id " + id + " not found"));
    }

    private ResponseEntity<Map<String, Object>> badRequest(String message) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(errorBody(400, message));
    }

    private Map<String, Object> errorBody(int status, String message) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("status", status);
        body.put("message", message);
        return body;
    }
}
