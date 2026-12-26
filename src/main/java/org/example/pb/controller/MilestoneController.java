package org.example.pb.controller;

//develop
import jakarta.validation.Valid;
import org.example.pb.dtos.Tasks.MilestoneRequestDto;
import org.example.pb.dtos.Tasks.MilestoneResponseDto;
import org.example.pb.services.Tasks.TaskService;
import org.example.pb.services.Utils.UtilsService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/milestone/{userId}")
public class MilestoneController {

    private final TaskService taskService;
    private final UtilsService utilsService;

    public MilestoneController(TaskService taskService, UtilsService utilsService) {
        this.taskService = taskService;
        this.utilsService = utilsService;
    }

    @PostMapping
    public ResponseEntity<MilestoneResponseDto> createMilestone(@RequestHeader("X-User-Id") String id,
                                                                @RequestBody @Valid MilestoneRequestDto milestoneRequestDto,
                                                                @RequestHeader("X-User-Role") String role,
                                                                @PathVariable Long userId){
        Long parseUserId=utilsService.getUserId(role,userId,Long.parseLong(id));
        return ResponseEntity.status(HttpStatus.OK).body(taskService.createMilestone(parseUserId,milestoneRequestDto));
    }

    @GetMapping()
    public  ResponseEntity<Page<MilestoneResponseDto>> getAllMilestone(@RequestHeader("X-User-Id") String id,
                                                                       @RequestParam(defaultValue = "0") int page,
                                                                       @RequestParam(defaultValue = "20") int size,
                                                                       @RequestParam String goalId,
                                                                       @PathVariable Long userId,
                                                                       @RequestHeader("X-User-Role") String role){
        Long parseUserId=utilsService.getUserId(role,userId,Long.parseLong(id));
        Sort sort= Sort.by(Sort.Direction.fromString("desc"),"createdAt");
        Pageable pageable= PageRequest.of(page,size,sort);
        return ResponseEntity.status(HttpStatus.OK).body(taskService.getAllMilestone(parseUserId,UUID.fromString(goalId),pageable));
    }

    @GetMapping("/milestoneId/{milestoneId}")
    public ResponseEntity<MilestoneResponseDto> getMilestoneById(@RequestHeader("X-User-Id") String id,
                                                                 @PathVariable UUID milestoneId,
                                                                 @PathVariable Long userId,
                                                                 @RequestHeader("X-User-Role") String role){
        Long parseUserId=utilsService.getUserId(role,userId,Long.parseLong(id));
        return ResponseEntity.status(HttpStatus.OK).body(taskService.getMilestoneById(parseUserId,milestoneId));
    }




}
