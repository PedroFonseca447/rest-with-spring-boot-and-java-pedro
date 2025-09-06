package br.com.pedro.rest_with_spring_boot_and_java_pedro.exception.handler;

import br.com.pedro.rest_with_spring_boot_and_java_pedro.exception.ExceptionResponse;
import br.com.pedro.rest_with_spring_boot_and_java_pedro.exception.UnsupportedMathOperationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import java.util.Date;

@RestControllerAdvice// assim se formata as excecoes de uma forma mais elegante e de forma global
public class CustomizedEntityResponseHandler extends ResponseEntityExceptionHandler {

    //uma exception generica
    @ExceptionHandler(Exception.class)//aqui define quais erros eles irao tratar
    public final ResponseEntity<ExceptionResponse>  handleAllExceptions(Exception ex, WebRequest request) {
        ExceptionResponse exceptionResponse = new ExceptionResponse(new Date(), ex.getMessage(), request.getDescription(false));
        return new ResponseEntity<>(exceptionResponse, HttpStatus.INTERNAL_SERVER_ERROR);
    }


    @ExceptionHandler(UnsupportedMathOperationException.class)
    public final ResponseEntity<ExceptionResponse>  handleBadRequestExceptions(UnsupportedMathOperationException ex, WebRequest request) {
        //nesse caso como eu criei uma .execeptio, essa ira ser customizada com uma mensagem separada e com outro status de erro
        ExceptionResponse exceptionResponse = new ExceptionResponse(new Date(), ex.getMessage(), request.getDescription(false));
        return new ResponseEntity<>(exceptionResponse, HttpStatus.BAD_REQUEST);
    }
}
