package org.example.pb.services.Tasks;

import org.example.pb.dtos.Tasks.*;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.UUID;

public interface TaskService {
    GoalResponseDto createGoal(Long id, GoalRequestDto goalRequestDto);
    GoalResponseDto UpdateGoal(Long id,GoalRequestDto goalRequestDto);
    String deleteGoal(Long id, UUID goalId);
    GoalResponseDto getGoalById(Long id, UUID goalId);
    Page<GoalResponseDto> getAllGoal(Long id, Pageable pageable);
    MilestoneResponseDto createMilestone(Long id, MilestoneRequestDto milestoneRequestDto);
    TaskResponseDto createTask(Long id,TaskRequestDto taskRequestDto);
    Page<MilestoneResponseDto> getAllMilestone(Long id,UUID goalId,Pageable pageable);
    MilestoneResponseDto getMilestoneById(Long id,UUID milestoneId);
    Page<TaskResponseDto> getAllTasks(Long id,UUID milestoneId,Pageable pageable);
}
