package cpbncs.serviceimplementation;

import cpbncs.client.AddressServiceClient;
import cpbncs.dto.AddressRequestDTO;
import cpbncs.dto.CustomerRequestDTO;
import cpbncs.model.Customer;
import cpbncs.repo.CustomerRepo;
import cpbncs.service.CustomerService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import java.time.LocalDate;

@Service
@Slf4j
@RequiredArgsConstructor
public class CustomerServiceImpl implements CustomerService {

    private final CustomerRepo customerRepo;
    
    private final AddressServiceClient addressServiceClient; 

    @Override
    public Integer createCustomer(CustomerRequestDTO dto) {
        log.info("called email id to check ", dto.getEmailId());

        AddressRequestDTO addressDTO = AddressRequestDTO.builder()
                .addressLine1(dto.getAddressLine1())
                .addressLine2(dto.getAddressLine2())
                .city(dto.getCity())
                .state(dto.getState())
                .pincode(dto.getPincode())
                .build();

        Integer savedAddressId = addressServiceClient.saveAddressAndGetId(addressDTO);
        log.info("Received Address id from address microservice", savedAddressId);

        Customer customer = Customer.builder()
                .firstName(dto.getFirstName())
                .lastName(dto.getLastName())
                .emailId(dto.getEmailId())
                .contactNo(dto.getContactNo())
                .addressId(savedAddressId)
                .gender(dto.getGender())
                .password(dto.getPassword())          
                .registrationDate(LocalDate.now())     
                .build();

        Customer saved = customerRepo.save(customer);
        log.info("Customer saved with address id comes from address microservice", saved.getCustomerId());
        return saved.getCustomerId();
    }
}