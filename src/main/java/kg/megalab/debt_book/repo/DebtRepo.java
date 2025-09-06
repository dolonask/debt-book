package kg.megalab.debt_book.repo;

import kg.megalab.debt_book.model.Debt;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface DebtRepo extends JpaRepository<Debt, Long> {
}
