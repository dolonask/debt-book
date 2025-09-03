package kg.megalab.debt_book.model;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Data;
import lombok.experimental.FieldDefaults;

@Entity
@Table(name = "persons")
@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Person {
    @Id
            @GeneratedValue
    Long id;
    String name;
    @Column(unique = true)
    String phoneNumber;
}
