package br.com.pedro.rest_with_spring_boot_and_java_pedro.controllers;

import br.com.pedro.rest_with_spring_boot_and_java_pedro.Service.PersonsService;
import br.com.pedro.rest_with_spring_boot_and_java_pedro.model.Person;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static org.apache.tomcat.util.http.parser.MediaType.*;

@RestController
@RequestMapping("/person")
public class PersonsController {
    @Autowired // que é quem injeta na Persons service, ele é liberado pelo @Service nas services
    private PersonsService service; // isso fica simplificado pelo @service do spring


    // aqui se cria os metodos que retornam as chamadas das services, no caso tu pega as coisas das paths do html e repassa ao
    //service q de la mapeia as models( claro q tem mais coisas no meio)

    @GetMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public Person findById( @PathVariable("id") Long id) {
            return service.findById(id);
    }

    @GetMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    public List<Person> findAll(){
        return service.findAll();
    }

    @PostMapping( consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public Person create(@RequestBody Person person) {
        return service.create(person);
    }

    @PutMapping(
            consumes = MediaType.APPLICATION_JSON_VALUE,
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    public Person update(@RequestBody Person person) {

        return service.update(person);
    }



    @DeleteMapping(value = "/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.notFound().build();//assim tu devolve 204 qnd apaga um elemento basicamente o status code correto
    }



}
