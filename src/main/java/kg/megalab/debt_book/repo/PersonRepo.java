package kg.megalab.debt_book.repo;

import kg.megalab.debt_book.model.Person;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PersonRepo extends JpaRepository<Person, Long> {


    boolean existsByPhoneNumber(String phoneNumber);

    @Query("select u from Person u where id in (:ids)")
    List<Person> findBorrowerAndLenderByIds(List<Long> ids);




}
