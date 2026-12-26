package org.example.pb.repository;

import org.example.pb.modules.Task;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface TaskRepository extends JpaRepository<Task, UUID> {
   Page<Task> findByMilestoneId(UUID milestoneId,Pageable pageable);
}
