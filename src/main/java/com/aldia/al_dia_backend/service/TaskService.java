package com.aldia.al_dia_backend.service;

import com.aldia.al_dia_backend.model.Task;
import com.aldia.al_dia_backend.dto.TaskUpdateDTO;

import java.util.List;

//aqui estamos definiendo el contrato, que operaciones debe ofrecer nuestro servicio
//define las operaciones de negocio que nosotros implementaremos.
public interface TaskService {

    //Task indica el metodo de retorno, un objeto de tipo Task - createTask, nombre del metodo - Task task, recibe una tarea como parametro
    Task createTask(Task task); //crea la tarea

    List<Task> getAllTasks(); //consulta todas las tareas

    Task getTaskById(Long id); //busca tarea por id

    Task updateTask(Long id, Task task); //actualiza una tarea

    //actualizacion unicamente de los campos modificados, más no de todos los campos
    Task patchTask(Long id, TaskUpdateDTO taskUpdateDTO);

    //no necesitamos que retorne un objeto
    void deleteTaskById(Long id); //elimina una tarea

}
