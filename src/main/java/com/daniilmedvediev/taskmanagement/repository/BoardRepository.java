package com.daniilmedvediev.taskmanagement.repository;

import com.daniilmedvediev.taskmanagement.model.Board;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BoardRepository extends JpaRepository<Board, Long> {
}
