package com.example.paymentinit.exception;

import com.example.paymentinit.openapi.model.Problem;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.net.URI;

@RestControllerAdvice
public class ApiExceptionHandler {

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Problem> handleBadRequest(IllegalArgumentException ex) {
        Problem p = new Problem();
        p.setType(URI.create("about:blank").toString());
        p.setTitle("Bad Request");
        p.setStatus(400);
        p.setDetail(ex.getMessage());
        return ResponseEntity.badRequest().body(p);
    }

    // Puedes agregar más handlers aquí
}
