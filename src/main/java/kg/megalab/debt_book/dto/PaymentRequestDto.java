package kg.megalab.debt_book.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AccessLevel;
import lombok.Data;
import lombok.experimental.FieldDefaults;

@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
public class PaymentRequestDto {
    @NotNull
    @Positive
    Long debtId;
    @Positive
    double payment;

}
