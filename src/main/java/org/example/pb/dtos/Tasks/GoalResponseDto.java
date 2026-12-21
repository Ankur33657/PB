package org.example.pb.dtos.Tasks;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.example.pb.modules.Goal;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;
import java.util.UUID;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class GoalResponseDto {

    private UUID id;
    private Long userId;
    private String title;
    private String description;
    private String category;
    private String priority;
    private String startDate;
    private String targetDate;
    private String status;
    private String createdAt;
    private String updatedAt;

    public static GoalResponseDto toGoalResponseDto(Goal goal){
        return new GoalResponseDto(goal.getId(),goal.getUser().getId(),goal.getTitle(),
                goal.getDescription(),goal.getCategory(),goal.getPriority().toString(),
                goal.getStartDate().toString(),goal.getTargetDate().toString(),
                goal.getStatus().toString(),goal.getCreatedAt().toString(),
                goal.getUpdatedAt().toString());
    }

}
