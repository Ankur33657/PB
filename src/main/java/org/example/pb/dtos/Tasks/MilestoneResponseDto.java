package org.example.pb.dtos.Tasks;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.example.pb.modules.Milestone;
import org.example.pb.modules.Task;

import java.util.List;
import java.util.UUID;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class MilestoneResponseDto {
    private String id;
    private String goalId;
    private String userId;
    private List<Task> tasks;
    private String title;
    private String descriptions;
    private String startDate;
    private String dueDate;
    private String status;
    private String priority;
    private String  createdAt;
    private String updatedAt;

    public  static  MilestoneResponseDto toMilestoneResponseDto(Milestone milestone){
        return new MilestoneResponseDto(milestone.getId().toString(),milestone.getGoalId().toString(),
                milestone.getUserId().toString(),
                milestone.getTasks(),milestone.getTitle(),milestone.getDescriptions(),
                milestone.getStartDate().toString(),milestone.getDueDate().toString(),
                milestone.getStatus().toString(),
                milestone.getPriority().toString(),milestone.getCreatedAt().toString(),
                milestone.getUpdatedAt().toString());
    }

}
