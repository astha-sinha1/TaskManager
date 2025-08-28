package com.astha.TaskManager.repositry;

import com.astha.TaskManager.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TaskRepositry extends JpaRepository<Task,Long> {
    List<Task> findByTitleContainingIgnoreCase(String keyword);
}
