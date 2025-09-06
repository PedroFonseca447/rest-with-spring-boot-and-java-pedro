package br.com.pedro.rest_with_spring_boot_and_java_pedro.exception;

import java.util.Date;

public record ExceptionResponse(Date timestamp, String details, String message) {

}
