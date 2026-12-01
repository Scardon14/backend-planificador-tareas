package com.aldia.al_dia_backend.repository;

import com.aldia.al_dia_backend.model.Task;
import org.springframework.data.jpa.repository.JpaRepository;

//define operaciones de persistencia que Spring Data JPA implementa.
public interface TaskRepository extends JpaRepository<Task, Long> {

}
