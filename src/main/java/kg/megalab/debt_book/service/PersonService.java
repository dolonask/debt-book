package kg.megalab.debt_book.service;

import jakarta.validation.Valid;
import kg.megalab.debt_book.dto.PersonDto;

import java.util.List;

public interface PersonService {
    @Valid PersonDto registerPerson(@Valid PersonDto personDto);

    PersonDto findPersonDtoById(Long personId);

    List<PersonDto> findPersonDtos(int pageNo, int pageSize);
}
