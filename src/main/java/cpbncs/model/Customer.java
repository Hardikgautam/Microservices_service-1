package cpbncs.model;

import cpbncs.enums.Gender;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Table(name = "customer_ms")      
@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Customer {

    @Id
    @SequenceGenerator(name = "generator", sequenceName = "CUSTID_SEQ", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "generator")
    private Integer customerId;

    private String firstName;
    private String lastName;
    private String emailId;
    private String contactNo;
    private Integer addressId;

    @Enumerated(EnumType.STRING)
    private Gender gender;

    @Column(name = "pwd")
    private String password;           

    private LocalDate registrationDate; 
}