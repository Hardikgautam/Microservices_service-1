package cpbncs.dto;

import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AddressRequestDTO {
    private String addressLine1;
    private String addressLine2;
    private String city;
    private String state;
    private String pincode;
}