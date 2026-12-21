package org.example.pb.dtos.User;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.pb.dtos.Tasks.GoalResponseDto;
import org.example.pb.modules.User;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserResponseDto {

    private Long id;
    private String email;
    private String employmentStatus;
    private String userRole;
    private String name;
    private List<GoalResponseDto> goals;
    private boolean verified;
    private String createdAt;
    private String updatedAt;

    public static UserResponseDto toUserResponseDto(User user) {
        return new UserResponseDto(
                user.getId(),
                user.getEmail(),
                user.getEmploymentStatus() != null ? user.getEmploymentStatus().toString() : null,
                user.getUserRole() != null ? user.getUserRole().toString() : null,
                user.getName(),
                user.getGoals() != null
                        ? user.getGoals().stream().map(GoalResponseDto::toGoalResponseDto).toList()
                        : List.of(),
                user.isVerified(),
                user.getCreatedAt() != null ? user.getCreatedAt().toString() : null,
                user.getUpdatedAt() != null ? user.getUpdatedAt().toString() : null
        );
    }
}