package kg.megalab.debt_book.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import kg.megalab.debt_book.dto.DebtCreateDto;
import kg.megalab.debt_book.dto.DebtDto;
import kg.megalab.debt_book.service.DebtService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/debt")
@Tag(name = "Debt Controller", description = "Управление долгами!")
public class DebtController {

    private final DebtService debtService;

    public DebtController(DebtService debtService) {
        this.debtService = debtService;
    }

    @Operation(summary = "Создание долга", description = "Создается запись долга между получателем и дарителем. ")
    @ApiResponse(responseCode = "201", description = "Запись успшено создана!")
    @PostMapping
    public ResponseEntity<?> createDebt(@RequestBody DebtCreateDto debtCreateDto){
        DebtDto debtDto = debtService.createDebt(debtCreateDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(debtDto);
    }

    @GetMapping("/{debtId}")
    @Operation(summary = "Получить объект DebtDto по ID долга")
    @ApiResponse(responseCode = "404", description = "Долг не найден")
    public ResponseEntity<?> getDebtById(@PathVariable Long debtId){
        DebtDto debtDto = debtService.findDebtDtoById(debtId);
        return ResponseEntity.ok(debtDto);
    }

    @GetMapping
    @Operation(summary = "Получить список всех долгов", description = "Получаем список долгов с пагинацией. Сортировка по должнику в алфавитном и дате ")
    @ApiResponse(responseCode = "204", description = "Список пустой!")
    public ResponseEntity<?> getAllDebts(@RequestParam int pageNo, @RequestParam int pageSize){
        List<DebtDto> debtDtos = debtService.findDebtDtosOrderByBorrowerAndBorrowDate(pageNo, pageSize);
        if (debtDtos.isEmpty())
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        return ResponseEntity.ok(debtDtos);
    }
}
