package kg.megalab.debt_book.service.impl;

import kg.megalab.debt_book.dto.DebtCreateDto;
import kg.megalab.debt_book.dto.DebtDto;
import kg.megalab.debt_book.exception.DebtNotFoundException;
import kg.megalab.debt_book.mapper.DebtMapper;
import kg.megalab.debt_book.model.Debt;
import kg.megalab.debt_book.model.Person;
import kg.megalab.debt_book.repo.DebtRepo;
import kg.megalab.debt_book.service.DebtService;
import kg.megalab.debt_book.service.PersonService;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@Service
public class DebtServiceImpl implements DebtService {

    private final DebtRepo debtRepo;
    private final PersonService personService;
    private final DebtMapper debtMapper;


    public DebtServiceImpl(DebtRepo debtRepo, PersonService personService) {
        this.debtRepo = debtRepo;
        this.personService = personService;
        this.debtMapper = DebtMapper.INSTANCE;
    }

    @Override
    public DebtDto createDebt(DebtCreateDto debtCreateDto) {

        Map<String, Person> people = personService.findBorrowerAndLenderByIds(debtCreateDto.getBorrowId(), debtCreateDto.getLenderId());

        Debt debt = new Debt();
        debt.setBorrowDate(LocalDateTime.now());
        debt.setBorrower(people.get("borrower"));
        debt.setLender(people.get("lender"));
        debt.setAmount(debtCreateDto.getAmount());
        debt.setRemainingAmount(debt.getAmount());

        debt = debtRepo.save(debt);
        return debtMapper.debtToDebtDto(debt);
    }

    @Override
    public DebtDto findDebtDtoById(Long debtId) {
        Debt debt = findDebtById(debtId);
        return debtMapper.debtToDebtDto(debt);
    }

    @Override
    public List<DebtDto> findDebtDtosOrderByBorrowerAndBorrowDate(int pageNo, int pageSize) {
        Pageable pageable = PageRequest.of(pageNo, pageSize);
        List<Debt> debts = debtRepo.findAllByOrderByBorrowerBorrowDate(pageable);
        return debtMapper.debtsToDebtDtos(debts);
    }

    @Override
    public Debt findDebtById(Long debtId) {
        return debtRepo.findById(debtId).orElseThrow(DebtNotFoundException::new);
    }

    @Override
    public void save(Debt debt) {
        debtRepo.save(debt);
    }


}
