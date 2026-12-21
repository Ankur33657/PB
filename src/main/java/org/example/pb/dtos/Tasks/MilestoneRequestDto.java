package org.example.pb.dtos.Tasks;

import jakarta.persistence.Column;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.example.pb.dtos.types.Priority;
import org.example.pb.dtos.types.Status;

import java.time.LocalDateTime;
import java.util.UUID;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class MilestoneRequestDto {

    @Column(nullable = false)
    private UUID goalId;

    @Column(nullable = false)
    private String title;

    private String descriptions;

    @Column(nullable = false)
    private LocalDateTime startDate;

    private LocalDateTime dueDate;

    @Enumerated(EnumType.STRING)
    private Status status;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private Priority priority;

}
