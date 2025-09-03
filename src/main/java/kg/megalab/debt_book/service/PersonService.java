package kg.megalab.debt_book.service;

import jakarta.validation.Valid;
import kg.megalab.debt_book.dto.PersonDto;

public interface PersonService {
    @Valid PersonDto registerPerson(@Valid PersonDto personDto);
}
