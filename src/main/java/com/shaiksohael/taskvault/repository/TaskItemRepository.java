package com.shaiksohael.taskvault.repository;

import com.shaiksohael.taskvault.model.TaskItem;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TaskItemRepository extends JpaRepository<TaskItem, Long> {
    List<TaskItem> findByCompleted(boolean completed);
    List<TaskItem> findByPriority(TaskItem.Priority priority);
}
