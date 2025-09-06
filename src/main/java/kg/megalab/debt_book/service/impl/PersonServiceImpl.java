package kg.megalab.debt_book.service.impl;

import kg.megalab.debt_book.dto.PersonDto;
import kg.megalab.debt_book.exception.PersonNotFoundException;
import kg.megalab.debt_book.exception.PhoneNumberUnique;
import kg.megalab.debt_book.mapper.PersonMapper;
import kg.megalab.debt_book.model.Person;
import kg.megalab.debt_book.repo.PersonRepo;
import kg.megalab.debt_book.service.PersonService;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class PersonServiceImpl implements PersonService {

    // DI
    private final PersonRepo personRepo;
    private final PersonMapper personMapper;

    public PersonServiceImpl(PersonRepo personRepo) {
        this.personRepo = personRepo;
        this.personMapper = PersonMapper.INSTANCE;
    }


    @Override
    public PersonDto registerPerson(PersonDto personDto) {
        if (personRepo.existsByPhoneNumber(personDto.getPhoneNumber()))
            throw new PhoneNumberUnique();

        Person person = personMapper.personDtoToPerson(personDto);
        person = personRepo.save(person);
        return personMapper.personToPersonDto(person);
    }

    @Override
    public PersonDto findPersonDtoById(Long personId) {
        Person person = personRepo.findById(personId).orElseThrow(PersonNotFoundException::new);
        return personMapper.personToPersonDto(person);
    }

    @Override
    public List<PersonDto> findPersonDtos(int pageNo, int pageSize) {
        Pageable pageable = PageRequest.of(pageNo, pageSize);
        List<Person> persons = personRepo.findAll(pageable).toList();
        return personMapper.personsToPersonDtos(persons);
    }

    @Override
    public Map<String, Person> findBorrowerAndLenderByIds(Long borrowId, Long lenderId) {

        //List<Person> people = personRepo.findBorrowerAndLenderByIds(List.of(borrowId, lenderId));

//        if (people.size() != 2)
//            throw new RuntimeException("Не найдены либо borrower, либо lender");

        Person borrower = personRepo.findById(borrowId).orElseThrow(PersonNotFoundException::new);
        Person lender = personRepo.findById(lenderId).orElseThrow(PersonNotFoundException::new);

        Map<String, Person> map = new HashMap<>();
        map.put("borrower", borrower);
        map.put("lender", lender);
        return map;

    }
}
