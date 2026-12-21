package org.example.pb.dtos.Tasks;

import jakarta.persistence.Column;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.example.pb.dtos.OnUpdate;
import org.example.pb.dtos.types.Priority;
import org.example.pb.dtos.types.Status;

import java.time.LocalDateTime;
import java.util.UUID;


@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class GoalRequestDto {

    @NotNull(groups = OnUpdate.class)
    private UUID id;


    @Column(nullable = false)
    private String title;

    private String description;

    @Column(nullable = false)
    private String category;

    private Priority priority;

    @Column(nullable = false)
    private LocalDateTime startDate;

    private LocalDateTime targetDate;

    @NotNull(groups = OnUpdate.class)
    @Enumerated(EnumType.STRING)
    private Status status;
}
