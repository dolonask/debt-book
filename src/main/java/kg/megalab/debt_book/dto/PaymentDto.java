package kg.megalab.debt_book.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AccessLevel;
import lombok.Data;
import lombok.experimental.FieldDefaults;

import java.time.LocalDateTime;

@FieldDefaults(level = AccessLevel.PRIVATE)
@Data
public class PaymentDto{
    Long paymentId;
    double payment;
    @JsonFormat(pattern = "dd.MM.yyyy HH:mm")
    LocalDateTime paymentDate;
    DebtDto debt;


}
