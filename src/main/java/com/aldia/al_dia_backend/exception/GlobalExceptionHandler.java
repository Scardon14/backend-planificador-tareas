package com.aldia.al_dia_backend.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

/*se encarga de contralizar el manejo de excepciones de la API
*@RestControllerAdvice, maneja excepciones de los controllers de forma global
* @ExceptionHandler(TaskNotFoundException.class), indica qe este metodo atendera espeficamente nuestra excepcion
* ResponseEntity, permite controlar el codigo HTTP y el cuerpo de la respuesta
* HttpStatus.NOT_FOUND, establece el codigo HTTP 404
* Map.of, construye un mapa con la info del error
* */
@RestControllerAdvice
public class GlobalExceptionHandler {

    //tarea no encontrada
    @ExceptionHandler(TaskNotFoundException.class)
    public ResponseEntity<Map<String, String>> handleTaskNotFound(TaskNotFoundException exception){

        Map<String, String> error = Map.of(
                "error", "Not Found","message", exception.getMessage());

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
    }

    //campo invalido
    /*
    * @ExceptionHandler, identifica la excepción que queremos manejar
    * getBindingResult(), obtiene el resultado de las validaciones
    * getFieldErrors(), obtiene los campos que incumplieron alguna regla
    * forEach(), recorre los errores encontrados
    * errors.put(), almacena el nombre del campo y su mensaje
    * HttpStatus.BAD_REQUEST, devuelve HTTP 400
    * HashMap: actúa como un diccionario temporal (clave-valor) que recopila los errores
    * de validación para poder enviarlos como un objeto JSON limpio y ordenado.
    * Map<String, String> errors = new HashMap<>(); Crea una "caja vacía" lista para ir guardando los fallos que se encuentren.
    * */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> handleValidationErrors(
            MethodArgumentNotValidException exception) {

        Map<String, String> errors = new HashMap<>();

        exception.getBindingResult()
                .getFieldErrors()
                .forEach(error ->
                        errors.put(error.getField(), error.getDefaultMessage())
                );

        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(errors);
    }
}
