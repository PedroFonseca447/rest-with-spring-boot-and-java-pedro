package br.com.pedro.rest_with_spring_boot_and_java_pedro.repositories;

import br.com.pedro.rest_with_spring_boot_and_java_pedro.model.Person;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PersonRepository extends JpaRepository<Person, Long> {
}
