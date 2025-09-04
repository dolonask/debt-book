package kg.megalab.debt_book.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import kg.megalab.debt_book.dto.PersonDto;
import kg.megalab.debt_book.service.PersonService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/person")
@Tag(name = "Person Controller", description = "API для управления сущностью Person")
public class PersonController {

    private final PersonService personService;

    public PersonController(PersonService personService) {
        this.personService = personService;
    }

    @PostMapping("")
    @Operation(summary = "Создание Person", description = "В этом методе создается объект Person")
    @ApiResponse(responseCode = "201", description = "Person успешно создан")
    @ApiResponse(responseCode = "409", description = "Номер Person уже существует в таблице")
    public ResponseEntity<?> registerPerson(@RequestBody @Valid PersonDto personDto){
        personDto = personService.registerPerson(personDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(personDto);

    }

    @Operation(summary = "Найти PersonDto по personId", description = "Получить Person по ID. Возращает после преобразования PersonDto")
    @ApiResponse(responseCode = "200", description = "Person найден по переданному ID")
    @ApiResponse(responseCode = "204", description = "Person не найден")
    @GetMapping("/{personId}")
    public ResponseEntity<?> getPersonById(@PathVariable Long personId){
        PersonDto personDto = personService.findPersonDtoById(personId);
        return ResponseEntity.ok(personDto);
    }

    @Operation(summary = "Получит список Person", description = "Получаем список пользователей по пагинации")
    @ApiResponse(responseCode = "200", description = "Список сформирован и возращен")
    @ApiResponse(responseCode = "204", description = "Список пустой")
    @GetMapping("/all")
    public ResponseEntity<?> getAllPeople(@RequestParam int pageNo, @RequestParam int pageSize){
        List<PersonDto> personDtos = personService.findPersonDtos(pageNo, pageSize);
        if (personDtos.isEmpty())
            return ResponseEntity.status(HttpStatus.NO_CONTENT).build();

        return ResponseEntity.ok(personDtos);
    }
}
