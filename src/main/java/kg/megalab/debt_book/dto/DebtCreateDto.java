package kg.megalab.debt_book.dto;

import lombok.AccessLevel;
import lombok.Data;
import lombok.experimental.FieldDefaults;

@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
public class DebtCreateDto {
    Long borrowId;
    Long lenderId;
    double amount;
}
