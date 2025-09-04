package kg.megalab.debt_book.mapper;

import kg.megalab.debt_book.dto.PersonDto;
import kg.megalab.debt_book.model.Person;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface PersonMapper {
    PersonMapper INSTANCE = Mappers.getMapper(PersonMapper.class);

    Person personDtoToPerson(PersonDto personDto);
    PersonDto personToPersonDto(Person person);

    List<PersonDto> personsToPersonDtos(List<Person> persons);


}
