package kg.megalab.debt_book.service;

import kg.megalab.debt_book.dto.DebtCreateDto;
import kg.megalab.debt_book.dto.DebtDto;

import java.util.List;

public interface DebtService {
    DebtDto createDebt(DebtCreateDto debtCreateDto);

    DebtDto findDebtDtoById(Long debtId);

    List<DebtDto> findDebtDtosOrderByBorrowerAndBorrowDate(int pageNo, int pageSize);
}
