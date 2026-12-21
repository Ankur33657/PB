package org.example.pb.repository;

import org.example.pb.modules.Goal;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface GoalRepository extends JpaRepository<Goal, UUID> {
    Page<Goal> findGoalByUserId(Long id, Pageable pageable);
}
