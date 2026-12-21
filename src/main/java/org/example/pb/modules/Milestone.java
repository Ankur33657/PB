package org.example.pb.modules;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.example.pb.dtos.types.Priority;
import org.example.pb.dtos.types.Status;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name="milestones")
@Getter
@Setter
@NoArgsConstructor
public class Milestone {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false)
    private Long userId;

    @Column(nullable = false)
    private UUID goalId;

    @OneToMany(
            mappedBy = "milestone",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    @JsonManagedReference
    private List<Task> tasks = new ArrayList<>();

    @Column(nullable = false)
    private String title;

    private String descriptions;

    @Column(nullable = false)
    private LocalDateTime startDate;

    private LocalDateTime dueDate;

    @Enumerated(EnumType.STRING)
    private Status status=Status.NOT_STARTED;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private Priority priority;

    @CreationTimestamp
    private LocalDateTime createdAt;

    @UpdateTimestamp
    private LocalDateTime updatedAt;


}
