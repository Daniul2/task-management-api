package com.daniilmedvediev.taskmanagement.controller;

import com.daniilmedvediev.taskmanagement.model.Board;
import com.daniilmedvediev.taskmanagement.model.Task;
import com.daniilmedvediev.taskmanagement.repository.BoardRepository;
import com.daniilmedvediev.taskmanagement.repository.TaskRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/tasks")
@RequiredArgsConstructor
public class TaskController {
    private final TaskRepository taskRepository;
    private final BoardRepository boardRepository;

    @GetMapping("/board/{boardId}")
    public Page<Task> getTasksByBoard(@PathVariable Long boardId, Pageable pageable) {
        return taskRepository.findAllByBoardId(boardId, pageable);
    }

    @GetMapping("/{id}")
    public Task getById(@PathVariable Long id) {
        return taskRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Task not found: " + id));
    }

    @PostMapping("/board/{boardId}")
    @ResponseStatus(HttpStatus.CREATED)
    public Task create(@PathVariable Long boardId, @RequestBody Task task) {
        Board board = boardRepository.findById(boardId)
                .orElseThrow(() -> new RuntimeException("Board not found: " + boardId));
        task.setBoard(board);
        return taskRepository.save(task);
    }

    @PutMapping("/{id}")
    public Task update(@PathVariable Long id, @RequestBody Task task) {
        Task existingTask = taskRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Task not found: " + id));

        existingTask.setTitle(task.getTitle());
        existingTask.setDescription(task.getDescription());
        existingTask.setPriority(task.getPriority());
        existingTask.setStatus(task.getStatus());
        existingTask.setDueDate(task.getDueDate());

        return taskRepository.save(existingTask);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        if (!taskRepository.existsById(id)) {
            throw new RuntimeException("Task not found: " + id);
        }
        taskRepository.deleteById(id);
    }
}
