package com.aldia.al_dia_backend.controller;

import com.aldia.al_dia_backend.dto.TaskUpdateDTO;
import com.aldia.al_dia_backend.model.Task;
import com.aldia.al_dia_backend.service.TaskService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController //indica que la clase atendera solicitus REST y devolvera respuestas JSON
@RequestMapping("/api/tasks") //define la ruta base
public class TaskController {

    //dependemos de la interfaz, no de la implementacion concreta.
    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    /* @GetMapping, indica que el metodo responde a solicitudes HTTP GET
    * List<Task>, devolvemos una lista de tareas
    * taskService.getAllTasks(), delega la consulta a la capa de negocio
    * Spring convierte automaticamnete la lista de objetos Task en JSON gracias a la anotacion
    * @RestController
    * */
    @GetMapping
    public List<Task> getAllTasks(){
        return taskService.getAllTasks();
    }

    /*
     * @GetMapping("/{id}"), define una ruta dinamica. -@PathVariable, captura el valor que viene en la url
     * Long id, recibe el identificador de la tarea - taskService.getTaskById(id), delega la busqueda al servicio
     * */
    @GetMapping("/{id}")
    public Task getTaskById(@PathVariable Long id){
        return taskService.getTaskById(id);
    }

    /*
    * @PostMapping, recibe solicitudes HTTP POST - @RequestBody, recibe el JSON enviado en el cuerpo de la peticion y
    * lo convierte en un objeto Task - Task task, representacion de la tarea recibida
    * taskService.createTask(task), delega su creación al Service, que utiliza el Repository para guardarla
    * @Valid, le indica a spring que valide el objeto recibido utilizando las restricciones declaradas en task
    * */
    @PostMapping
    public Task createTask(@Valid @RequestBody Task task){
        return taskService.createTask(task);
    }

    /*
    *actualizamos la tarea, recibimos el valor de la variable mediante PathVariable
    * y los datos nuevos mediante RequestBody.
    * El Controller delega la actualización al Service, que busca la tarea existente,
    * modifica sus atributos y guarda los cambios.
    * */
    @PutMapping("/{id}")
    public Task updateTask(@RequestBody Task task, @PathVariable Long id){
        return taskService.updateTask(id, task);
    }

    @PatchMapping("/{id}")
    public Task patchTask(
            @PathVariable Long id,
            @RequestBody TaskUpdateDTO taskUpdateDTO) {

        return taskService.patchTask(id, taskUpdateDTO);
    }
    /*
    * ResponseEntity.noContent().build(): devuelve HTTP 204 No Content,
    * indicando que la eliminación fue exitosa y no hay contenido que devolver.
    * utilizamos 204 y no 200, porque estamos indicando que la operación se completó
    * correctamente sin necesidad de enviar un cuerpo de respuesta.
    * */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTaskById(@PathVariable Long id) {
        taskService.deleteTaskById(id);
        return ResponseEntity.noContent().build();
    }

}
