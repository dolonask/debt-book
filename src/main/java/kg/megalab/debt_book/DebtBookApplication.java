package kg.megalab.debt_book;

import kg.megalab.debt_book.dto.PersonDto;
import kg.megalab.debt_book.service.PersonService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class DebtBookApplication implements CommandLineRunner {

	private final PersonService personService;

    public DebtBookApplication(PersonService personService) {
        this.personService = personService;
    }

    public static void main(String[] args) {
		SpringApplication.run(DebtBookApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		PersonDto personDto = new PersonDto();
		personDto.setName("Aa");
		personDto.setPhoneNumber("11111");

		PersonDto personDto1 = new PersonDto();
		personDto1.setName("Bb");
		personDto1.setPhoneNumber("55555");

		personService.registerPerson(personDto);
		personService.registerPerson(personDto1);
	}
}
