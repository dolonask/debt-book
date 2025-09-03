package kg.megalab.debt_book.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AccessLevel;
import lombok.Data;
import lombok.experimental.FieldDefaults;

@FieldDefaults(level = AccessLevel.PRIVATE)
@Data
public class PersonDto {
    Long id;
    @NotBlank
    @Size(min = 2)
    String name;
    @NotBlank
    String phoneNumber;
}

