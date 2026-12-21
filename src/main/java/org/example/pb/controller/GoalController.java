package org.example.pb.controller;

import jakarta.validation.Valid;
import org.example.pb.dtos.OnUpdate;
import org.example.pb.dtos.Tasks.GoalRequestDto;
import org.example.pb.dtos.Tasks.GoalResponseDto;
import org.example.pb.services.Tasks.TaskService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/goal")
public class GoalController {

    private final TaskService taskService;

    public GoalController(TaskService taskService) {
        this.taskService = taskService;
    }

    @PostMapping
    public ResponseEntity<GoalResponseDto> CreateGoal(@RequestHeader("X-User-Id") String id, @Valid @RequestBody GoalRequestDto goalRequestDto){
        return ResponseEntity.status(HttpStatus.CREATED).body(taskService.createGoal(Long.parseLong(id),goalRequestDto));
    }

    @PutMapping
    public ResponseEntity<GoalResponseDto> UpdateGoal(@RequestHeader("X-User-Id") String id,@Validated(OnUpdate.class)
                                                      @RequestBody GoalRequestDto goalRequestDto){
        return ResponseEntity.status(HttpStatus.OK).body(taskService.UpdateGoal(Long.parseLong(id),goalRequestDto));
    }

    @DeleteMapping("/{goalId}")
    public  ResponseEntity<String> deleteGoal(@RequestHeader("X-User-Id") String id, @PathVariable UUID goalId){
        return ResponseEntity.status(HttpStatus.OK).body(taskService.deleteGoal(Long.parseLong(id),goalId));
    }

    @GetMapping("/{goalId}")
    public ResponseEntity<GoalResponseDto> getGoalbyId(@RequestHeader("X-User-Id") String id,@PathVariable UUID goalId){
        return ResponseEntity.status(HttpStatus.OK).body(taskService.getGoalById(Long.parseLong(id),goalId));
    }

    @GetMapping
    public ResponseEntity<Page<GoalResponseDto>> getAllGoal(@RequestHeader("X-User-Id") String id,
                                                            @RequestParam(defaultValue = "0") int page,
                                                            @RequestParam(defaultValue = "20") int size){

        Sort sort= Sort.by(Sort.Direction.fromString("desc"),"createdAt");
        Pageable pageable= PageRequest.of(page,size,sort);
        return  ResponseEntity.status(HttpStatus.OK).body(taskService.getAllGoal(Long.parseLong(id),pageable));
    }



}
