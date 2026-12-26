package org.example.pb.controller;
import jakarta.validation.Valid;
import org.example.pb.dtos.Tasks.TaskRequestDto;
import org.example.pb.dtos.Tasks.TaskResponseDto;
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
@RequestMapping("/api/task/{userId}")
public class TaskController {

    private final TaskService taskService;
    private final UtilsService utilsService;

    public TaskController(TaskService taskService, UtilsService utilsService) {
        this.taskService = taskService;
        this.utilsService = utilsService;
    }

    @PostMapping
    public ResponseEntity<TaskResponseDto> createTask(@PathVariable Long userId,
                                                      @RequestHeader("X-User-Id") String id,
                                                      @RequestHeader("X-User-Role") String role,
                                                      @RequestBody @Valid TaskRequestDto taskRequestDto){
        Long parseUserId=utilsService.getUserId(role,userId,Long.parseLong(id));
        return  ResponseEntity.status(HttpStatus.OK).body(taskService.createTask(parseUserId,taskRequestDto));
    }

    @GetMapping
    public ResponseEntity<Page<TaskResponseDto>> getAllTasks(@RequestParam(defaultValue = "0") int page,
                                                             @RequestParam(defaultValue = "20") int size,
                                                             @RequestParam String milestoneId,
                                                             @RequestHeader("X-User-Id") String id,
                                                             @RequestHeader("X-User-Role") String role,
                                                             @PathVariable Long userId){
        Long parseUserId=utilsService.getUserId(role,userId,Long.parseLong(id));
        Sort sort=Sort.by(Sort.Direction.fromString("desc"),"createdAt");
        Pageable pageable= PageRequest.of(page,size,sort);
        return ResponseEntity.status(HttpStatus.OK).body(taskService.getAllTasks(parseUserId,UUID.fromString(milestoneId),pageable));

    }
}
