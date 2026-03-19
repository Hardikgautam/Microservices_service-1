package cpbncs.controller;

import cpbncs.dto.CustomerRequestDTO;
import cpbncs.service.CustomerService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/customer")
@RequiredArgsConstructor
@Slf4j
@CrossOrigin(origins = "http://localhost:3000")
public class CustomerController {

    private final CustomerService customerService;

    @PostMapping("/create")
    public ResponseEntity<String> createCustomer(@RequestBody CustomerRequestDTO dto) {
        log.info("CustomerController.createCustomer called");
        Integer customerId = customerService.createCustomer(dto);
        return ResponseEntity.ok("Customer created with ID: " + customerId);
    }
}