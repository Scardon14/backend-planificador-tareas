package com.aldia.al_dia_backend.exception;

/*
* extends RuntimeException, nuestra excepcion hereda el comportamiento de una
* excepcion no comprobada de java,
* TaskNotFoundException, representa que una tarea no fue encontrada, super(message), envia el mensaje al
* constructir de la clase padre, asi diferenciamos una tarea inexistente de otro error
* */

public class TaskNotFoundException  extends RuntimeException{

    public TaskNotFoundException(String message){
        super(message);
    }
}
