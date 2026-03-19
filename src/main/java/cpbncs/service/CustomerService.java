package cpbncs.service;

import cpbncs.dto.CustomerRequestDTO;

public interface CustomerService {
    Integer createCustomer(CustomerRequestDTO dto);
}