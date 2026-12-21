package org.example.pb.repository;

import org.example.pb.modules.Milestone;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface MilestoneRepository extends JpaRepository<Milestone, UUID> {
    Page<Milestone> findMilestoneByGoalIdAndUserId(UUID goalId,Long userId, Pageable pageable);
    Optional<Milestone> findByIdAndGoalIdAndUserId(UUID id, UUID goalId, Long userId);
}
