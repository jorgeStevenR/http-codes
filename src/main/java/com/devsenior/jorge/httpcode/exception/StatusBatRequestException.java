package com.devsenior.jorge.httpcode.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(value =HttpStatus.BAD_REQUEST, reason = "El valor procesado no es correcto" )
public class StatusBatRequestException extends RuntimeException{
    
}
