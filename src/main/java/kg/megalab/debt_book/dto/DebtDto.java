package kg.megalab.debt_book.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AccessLevel;
import lombok.Data;
import lombok.experimental.FieldDefaults;

import java.time.LocalDateTime;

@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
public class DebtDto {

    Long id;
    PersonDto borrower;
    PersonDto lender;
    @JsonFormat(pattern = "dd.MM.yyyy HH:mm")
    LocalDateTime borrowDate;
    double amount;
    double remainingAmount;


}
