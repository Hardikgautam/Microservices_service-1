package cpbncs.dto;

import cpbncs.enums.Gender;
import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CustomerRequestDTO {
    private String firstName;
    private String lastName;
    private String emailId;
    private String contactNo;
    private Gender gender;
    private String password;
    private String addressLine1;
    private String addressLine2;
    private String city;
    private String state;
    private String pincode;
}