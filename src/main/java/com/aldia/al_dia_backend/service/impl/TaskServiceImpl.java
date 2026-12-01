package com.aldia.al_dia_backend.service.impl;

import com.aldia.al_dia_backend.dto.TaskUpdateDTO;
import com.aldia.al_dia_backend.exception.TaskNotFoundException;
import com.aldia.al_dia_backend.model.Task;
import com.aldia.al_dia_backend.repository.TaskRepository;
import com.aldia.al_dia_backend.service.TaskService;
import org.springframework.stereotype.Service;

import java.util.List;
/*
* el service le indica a Spring que esta clase contiene la logica de negocio
* y debe que debe registrarla como un componente administrado por el contenedor de Spring
*
* con implements decimos que TaskServiceImpl se compromete a implementar los metodos definidos en la interfaz TaskService
* */
@Service
public class TaskServiceImpl implements TaskService {
    //inyectamos TaskRepository y usamos final porque queremos que la dependencia se asigne una sola vez, durante la construccion del obj
    private final TaskRepository taskRepository;

    public TaskServiceImpl(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    @Override
    public Task createTask(Task task) {
        return taskRepository.save(task); // solicita a JPA guardar ka tarea en MYQL y devuelve la tarea guardada con el id
    }

    /*indicamos que devolvemos una lista de tareas, usamos el metodo heredado de JpaRepository findAll()
    * y devolvemos todas la tareas que encuentre la BD*/
    @Override
    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }

    /*
    * el metodo findById() no devuelve directamente una tarea sino un: Optional<Task>, porque puede ocurrir que la tarea exista o no
    * Optional, representa un valor que puede estar presente o ausente.
    * orElseThrow(), este metodo permite el valor si existe o lanzar una excepcion en caso de que no.
    * */
    @Override
    public Task getTaskById(Long id) {
        return taskRepository.findById(id)
                .orElseThrow(()-> new TaskNotFoundException("No se ha encontrada la tarea con ID: " + id));
    }

    //actualizacion completa de una tarea

    @Override
    public Task updateTask(Long id, Task task) {

        //para actualizarla, primero buscamos que la tarea exista (la busca en la bd) y si no enviamos la excepcion
        Task existingTask = taskRepository.findById(id)
                .orElseThrow(()-> new TaskNotFoundException("No se ha encontrada la tarea con ID: " + id));

        /*despues de obtener la tarea aqui actualizamos sus propiedades.
        tomamos el atributo que llega en la peticion y lo asignamos a la tarea existente*/
        existingTask.setName(task.getName());
        existingTask.setDescription(task.getDescription());
        existingTask.setAssignedTo(task.getAssignedTo());
        existingTask.setDueDate(task.getDueDate());
        existingTask.setStatus(task.getStatus());

        //guardamos los cambios
        return taskRepository.save(existingTask);
    }


    /*actualizacion parcial de una tarea
    * la buscamos por id y si no existe lanzamos la excepcion
    * revisamos cada campo del dto, su un campo llega con valor actualizamos ese atributo
    * si lle como null, conservamos el valor anterior, y se guarda la tarea modificada
    * null significa que el campo no se modificara*/
    @Override
    public Task patchTask(Long id, TaskUpdateDTO taskUpdateDTO) {

        Task existingTask = taskRepository.findById(id)
                .orElseThrow(() -> new TaskNotFoundException("No se ha encontrada la tarea con ID: " + id));

        if (taskUpdateDTO.getName() != null) {
            existingTask.setName(taskUpdateDTO.getName());
        }

        if (taskUpdateDTO.getDescription() != null) {
            existingTask.setDescription(taskUpdateDTO.getDescription());
        }

        if (taskUpdateDTO.getAssignedTo() != null) {
            existingTask.setAssignedTo(taskUpdateDTO.getAssignedTo());
        }

        if (taskUpdateDTO.getDueDate() != null) {
            existingTask.setDueDate(taskUpdateDTO.getDueDate());
        }

        if (taskUpdateDTO.getStatus() != null) {
            existingTask.setStatus(taskUpdateDTO.getStatus());
        }

        return taskRepository.save(existingTask);
    }

    @Override
    public void deleteTaskById(Long id) {

        Task existingTask = taskRepository.findById(id)
                .orElseThrow(()-> new TaskNotFoundException("No se ha encontrada la tarea con ID: " + id));
        taskRepository.delete(existingTask);


    }
}
