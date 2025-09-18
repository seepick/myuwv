package com.github.seepick.myuwv.persistence;

import com.github.seepick.myuwv.model.PersonDbo;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PersonDboRepository extends JpaRepository<PersonDbo, Long> {
    // https://docs.spring.io/spring-data/jpa/reference/jpa/query-methods.html

//    @Query("select p from Person p where p.xx = ?1")
//    Person findByXx(Object xx);
}
