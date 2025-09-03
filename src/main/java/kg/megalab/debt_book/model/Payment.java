package kg.megalab.debt_book.model;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Data;
import lombok.experimental.FieldDefaults;

import java.time.LocalDateTime;

@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
@Entity
@Table(name = "payments")
public class Payment {
    @Id
            @GeneratedValue
    Long id;
    double amount;
    LocalDateTime paymentDate;
    @ManyToOne
    @JoinColumn(name = "debt_id", nullable = false)
    Debt debt;
    

}
