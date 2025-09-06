package kg.megalab.debt_book.repo;

import kg.megalab.debt_book.model.Debt;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.w3c.dom.stylesheets.LinkStyle;

import java.util.List;


@Repository
public interface DebtRepo extends JpaRepository<Debt, Long> {

    @Query("select u from Debt u order by u.borrower.id, u.id")
    List<Debt> findAllByOrderByBorrowerBorrowDate(Pageable pageable);


}
