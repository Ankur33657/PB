package org.example.pb.controller;

//develop
import jakarta.validation.Valid;
import org.example.pb.dtos.Tasks.MilestoneRequestDto;
import org.example.pb.dtos.Tasks.MilestoneResponseDto;
import org.example.pb.services.Tasks.TaskService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/milestone")
public class MilestoneController {

    private final TaskService taskService;

    public MilestoneController(TaskService taskService) {
        this.taskService = taskService;
    }

    @PostMapping
    public ResponseEntity<MilestoneResponseDto> createMilestone(@RequestHeader("X-User-Id") String id, @RequestBody @Valid MilestoneRequestDto milestoneRequestDto){
        return ResponseEntity.status(HttpStatus.OK).body(taskService.createMilestone(Long.parseLong(id),milestoneRequestDto));
    }

    @GetMapping()
    public  ResponseEntity<Page<MilestoneResponseDto>> getAllMilestone(@RequestHeader("X-User-Id") String id,
                                                                       @RequestParam(defaultValue = "0") int page,
                                                                       @RequestParam(defaultValue = "20") int size,
                                                                       @RequestParam String goalId){
        Sort sort= Sort.by(Sort.Direction.fromString("desc"),"createdAt");
        Pageable pageable= PageRequest.of(page,size,sort);
        return ResponseEntity.status(HttpStatus.OK).body(taskService.getAllMilestone(Long.parseLong(id),UUID.fromString(goalId),pageable));
    }

    @GetMapping("goalId/{goalId}/milestoneId/{milestoneId}")
    public ResponseEntity<MilestoneResponseDto> getMilestoneById(@RequestHeader("X-User-Id") String id,@PathVariable UUID goalId,@PathVariable UUID milestoneId){
        return ResponseEntity.status(HttpStatus.OK).body(taskService.getMilestoneById(Long.parseLong(id),goalId,milestoneId));
    }




}
