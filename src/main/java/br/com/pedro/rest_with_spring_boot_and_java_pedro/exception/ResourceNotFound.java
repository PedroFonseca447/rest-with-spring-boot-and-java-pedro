package br.com.pedro.rest_with_spring_boot_and_java_pedro.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.NOT_FOUND)
public class ResourceNotFound extends RuntimeException {

    //atribui a exceção um status quote correto

    public ResourceNotFound(String message) {
        super(message);
    }
}
