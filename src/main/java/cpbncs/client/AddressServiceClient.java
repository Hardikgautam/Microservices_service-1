package cpbncs.client;

import cpbncs.dto.AddressRequestDTO;
import cpbncs.model.AddressResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
@Slf4j
public class AddressServiceClient {

    private final RestTemplate restTemplate;
    private final String addressServiceUrl;

    public AddressServiceClient(RestTemplate restTemplate,
                                @Value("${address.service.url}") String addressServiceUrl) {
        this.restTemplate = restTemplate;
        this.addressServiceUrl = addressServiceUrl;
    }

    public Integer saveAddressAndGetId(AddressRequestDTO dto) {
        String url = addressServiceUrl + "/addresses/save";
        log.info("Calling Address MS at: {}", url);

        AddressResponse response = restTemplate.postForObject(
                url, dto, AddressResponse.class);

        if (response == null || response.getAddressId() == null) {
            throw new RuntimeException("Address MS returned null response");
        }
        log.info("Address saved with id: {}", response.getAddressId());
        return response.getAddressId();
    }
}