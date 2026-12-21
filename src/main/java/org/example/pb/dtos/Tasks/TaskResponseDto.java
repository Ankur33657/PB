package org.example.pb.dtos.Tasks;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.example.pb.modules.Task;

import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class TaskResponseDto {

    private String id;
    private UUID milestoneId;
    private String title;
    private String descriptions;
    private String startDate;
    private String targetDate;
    private String createdAt;
    private String updatedAt;

    public  static TaskResponseDto  toTaskResponseDto(Task task){
        return  new TaskResponseDto(task.getId().toString(),task.getMilestone().getId(),task.getTitle(),task.getDescription(),
                task.getStartDate().toString(),task.getTargetDate().toString()
                ,task.getCreatedAt().toString(),
                task.getUpdatedAt().toString());
    }
}
