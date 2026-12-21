package org.example.pb.dtos.Tasks;

import jakarta.persistence.Column;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class TaskRequestDto {

    @Column(nullable = false)
    private UUID milestoneId;

    @Column(nullable = false)
    private String title;

    @Column(nullable = false)
    private String descriptions;

    @Column(nullable = false)
    private LocalDateTime startDate;

    @Column(nullable = false)
    private LocalDateTime targetDate;



}
