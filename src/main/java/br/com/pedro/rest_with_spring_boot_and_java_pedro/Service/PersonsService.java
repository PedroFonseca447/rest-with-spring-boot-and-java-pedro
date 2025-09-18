package br.com.pedro.rest_with_spring_boot_and_java_pedro.Service;



import java.util.List;
import java.util.logging.Logger;

import br.com.pedro.rest_with_spring_boot_and_java_pedro.exception.ResourceNotFound;
import br.com.pedro.rest_with_spring_boot_and_java_pedro.model.Person;
import br.com.pedro.rest_with_spring_boot_and_java_pedro.repositories.PersonRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.concurrent.atomic.AtomicInteger;

//aqui nessa camada se faz as operações para adicionar uma nova pessoa, consultar o banco, apagar alguem...
@Service// facilita na hora de utilizar essa service no codigo sem rfica a declarando dnv
public class PersonsService {


    private final  AtomicInteger counter = new AtomicInteger();

    private Logger logger = Logger.getLogger(PersonsService.class.getName());

    @Autowired
    PersonRepository personRepository;

    public List<Person> findAll()
    {
        logger.info("Find all people");


        return personRepository.findAll();//quem fornece é o spring ja
    }

    public Person findById(Long id) {
        logger.info("Find one person");


        return personRepository.findById(id).orElseThrow(() -> new ResourceNotFound("Id not found"));

    }

    public Person create(Person person) {
        logger.info("Create new person");
       // se o banco fosse conectado, ja estariamos ligados nele por aqui ja


        return  personRepository.save(person);
    }

    public void delete(Long id) {
        logger.info("Delete one person");

        Person personRemove = personRepository.findById(id).orElseThrow(() -> new ResourceNotFound("Id not found"));
        ;

         personRepository.delete(personRemove);
    }


    public Person update(Person person) {
        logger.info("Update person");
        Person entity = personRepository.findById(person.getId()).orElseThrow(() -> new ResourceNotFound("Id not found"));

        entity.setFirstName( person.getFirstName());
        entity.setLastName(person.getLastName());
        entity.setGender(person.getGender());
        entity.setAddress(person.getAddress());
        return personRepository.save(entity);
    }


}
