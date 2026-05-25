package com.daniilmedvediev.taskmanagement.repository;

import com.daniilmedvediev.taskmanagement.model.Task;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {
    List<Task> findAllByBoardId(Long boardId);
    Page<Task> findAllByBoardId(Long boardId, Pageable pageable);
}
