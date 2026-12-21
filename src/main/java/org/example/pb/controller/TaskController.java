package org.example.pb.controller;
import jakarta.validation.Valid;
import org.example.pb.dtos.Tasks.TaskRequestDto;
import org.example.pb.dtos.Tasks.TaskResponseDto;
import org.example.pb.services.Tasks.TaskService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/task")
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @PostMapping
    public ResponseEntity<TaskResponseDto> createTask(@RequestBody @Valid TaskRequestDto taskRequestDto){
        return  ResponseEntity.status(HttpStatus.OK).body(taskService.createTask(taskRequestDto));
    }
}
