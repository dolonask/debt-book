package kg.megalab.debt_book.service;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import kg.megalab.debt_book.dto.DebtCreateDto;
import kg.megalab.debt_book.dto.DebtDto;
import kg.megalab.debt_book.model.Debt;

import java.util.List;

public interface DebtService {
    DebtDto createDebt(DebtCreateDto debtCreateDto);

    DebtDto findDebtDtoById(Long debtId);

    List<DebtDto> findDebtDtosOrderByBorrowerAndBorrowDate(int pageNo, int pageSize);

    Debt findDebtById(@NotNull @Positive Long debtId);

    void save(Debt debt);
}
