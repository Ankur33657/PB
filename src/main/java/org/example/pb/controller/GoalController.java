package org.example.pb.controller;

import jakarta.validation.Valid;
import org.example.pb.dtos.OnUpdate;
import org.example.pb.dtos.Tasks.GoalRequestDto;
import org.example.pb.dtos.Tasks.GoalResponseDto;
import org.example.pb.services.Tasks.TaskService;
import org.example.pb.services.Utils.UtilsService;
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
@RequestMapping("/api/goal/{userId}")
public class GoalController {

    private final TaskService taskService;
    private final UtilsService utilsService;

    public GoalController(TaskService taskService, UtilsService utilsService) {
        this.taskService = taskService;
        this.utilsService = utilsService;
    }

    @PostMapping()
    public ResponseEntity<GoalResponseDto> CreateGoal(@RequestHeader("X-User-Id") String id,
                                                      @RequestHeader("X-User-Role") String role,
                                                      @Valid @RequestBody GoalRequestDto goalRequestDto,
                                                      @PathVariable Long userId){
        Long parseUserId=utilsService.getUserId(role,userId,Long.parseLong(id));
        return ResponseEntity.status(HttpStatus.CREATED).body(taskService.createGoal(parseUserId,goalRequestDto));
    }

    @PutMapping
    public ResponseEntity<GoalResponseDto> UpdateGoal(@RequestHeader("X-User-Id") String id,
                                                      @Validated(OnUpdate.class)
                                                      @RequestBody GoalRequestDto goalRequestDto,
                                                      @RequestHeader("X-User-Role") String role,
                                                      @PathVariable Long userId){
        Long parseUserId=utilsService.getUserId(role,userId,Long.parseLong(id));
        return ResponseEntity.status(HttpStatus.OK).body(taskService.UpdateGoal(parseUserId,goalRequestDto));
    }

    @DeleteMapping("/{goalId}")
    public  ResponseEntity<String> deleteGoal(@RequestHeader("X-User-Id") String id,
                                              @PathVariable UUID goalId,
                                              @PathVariable Long userId,
                                              @RequestHeader("X-User-Role") String role){
        Long parseUserId=utilsService.getUserId(role,userId,Long.parseLong(id));
        return ResponseEntity.status(HttpStatus.OK).body(taskService.deleteGoal(parseUserId,goalId));
    }

    @GetMapping("/{goalId}")
    public ResponseEntity<GoalResponseDto> getGoalbyId(@RequestHeader("X-User-Id") String id,
                                                       @PathVariable UUID goalId,
                                                       @PathVariable Long userId,
                                                       @RequestHeader("X-User-Role") String role){
        Long parseUserId=utilsService.getUserId(role,userId,Long.parseLong(id));
        return ResponseEntity.status(HttpStatus.OK).body(taskService.getGoalById(parseUserId,goalId));
    }

    @GetMapping
    public ResponseEntity<Page<GoalResponseDto>> getAllGoal(@RequestHeader("X-User-Id") String id,
                                                            @RequestParam(defaultValue = "0") int page,
                                                            @RequestParam(defaultValue = "20") int size,
                                                            @RequestHeader("X-User-Role") String role,
                                                            @PathVariable Long userId){
        Long parseUserId=utilsService.getUserId(role,userId,Long.parseLong(id));

        Sort sort= Sort.by(Sort.Direction.fromString("desc"),"createdAt");
        Pageable pageable= PageRequest.of(page,size,sort);
        return  ResponseEntity.status(HttpStatus.OK).body(taskService.getAllGoal(parseUserId,pageable));
    }



}
