package kg.megalab.debt_book.repo;

import kg.megalab.debt_book.model.Person;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PersonRepo extends JpaRepository<Person, Long> {


    boolean existsByPhoneNumber(String phoneNumber);
}
