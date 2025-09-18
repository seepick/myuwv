package com.github.seepick.myuwv.persistence;

import com.github.seepick.myuwv.model.PersonFactory;
import lombok.val;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import static org.assertj.core.api.Assertions.assertThat;

// https://www.baeldung.com/junit-datajpatest-repository
@DataJpaTest(properties = {
        "spring.datasource.url=jdbc:h2:mem:testdb",
        "spring.jpa.hibernate.ddl-auto=create-drop"
})
public class PersonDboRepositoryTest {

    @Autowired
    private PersonDboRepository repository;

    @Test
    void whenSavePerson_thenReturnItAgain() {
        val person = PersonFactory.dbo();
        val savedPerson = repository.save(person);

        assertThat(savedPerson).isNotNull();
        assertThat(savedPerson.getId()).isNotNull();
        assertThat(savedPerson.getName()).isEqualTo(person.getName());
        assertThat(savedPerson.getAge()).isEqualTo(person.getAge());
    }

    @Test
    void givenSavedPerson_whenFindAll_thenReturnOnlyIt() {
        val person = PersonFactory.dbo();
        repository.save(person);

        assertThat(repository.findAll()).containsOnly(person);
    }

    @Test
    void givenSavedPerson_whenFindById_thenReturnIt() {
        val person = PersonFactory.dbo();
        val savedPerson = repository.save(person);

        assertThat(repository.findById(savedPerson.getId())).contains(savedPerson);
    }
}
