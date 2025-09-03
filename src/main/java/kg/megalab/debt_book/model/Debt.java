package kg.megalab.debt_book.model;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Data;
import lombok.experimental.FieldDefaults;

import java.time.LocalDateTime;

@Entity
@Table(name = "debts")
@FieldDefaults(level = AccessLevel.PRIVATE)
@Data
public class Debt {
    @Id
            @GeneratedValue
    Long id;
    double amount;
    LocalDateTime borrowDate;
    double remainingAmount;

    @ManyToOne
    @JoinColumn(name = "lender_id", nullable = false)
    Person lender;

    @ManyToOne
    @JoinColumn(name = "borrower_id", nullable = false)
    Person borrower;
}
