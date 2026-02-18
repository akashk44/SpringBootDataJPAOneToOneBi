package in.akash.entity;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
public class Passport {

    @Id
    private String passportId;
    private LocalDate expiryDate;

    @OneToOne(cascade = CascadeType.ALL, mappedBy = "passport")
    Person person;

}
