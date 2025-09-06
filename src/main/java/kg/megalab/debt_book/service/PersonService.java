package kg.megalab.debt_book.service;

import jakarta.validation.Valid;
import kg.megalab.debt_book.dto.PersonDto;
import kg.megalab.debt_book.model.Person;

import java.util.List;
import java.util.Map;

public interface PersonService {
    @Valid PersonDto registerPerson(@Valid PersonDto personDto);

    PersonDto findPersonDtoById(Long personId);

    List<PersonDto> findPersonDtos(int pageNo, int pageSize);

    Map<String, Person> findBorrowerAndLenderByIds(Long borrowId, Long lenderId);
}
