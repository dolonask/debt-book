package kg.megalab.debt_book.mapper;

import kg.megalab.debt_book.dto.PersonDto;
import kg.megalab.debt_book.model.Person;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface PersonMapper {
    PersonMapper INSTANCE = Mappers.getMapper(PersonMapper.class);

    Person personDtoToPerson(PersonDto personDto);
    PersonDto personToPersonDto(Person person);


}
