package in.ashokit.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.GenericGenerator;

@Entity
@Table(name = "CUSTOMERS")
@NoArgsConstructor
@AllArgsConstructor
@Data
public class Customer {
    @Id
    @GenericGenerator(name = "mygen", strategy = "in.ashokit.generator.MyIdGenerator")
    @GeneratedValue(generator = "mygen")
    private Long customerId;
    private String customerName;
    private String customerEmail;

}
