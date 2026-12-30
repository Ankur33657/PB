package org.example.pb.services.Tasks;

import org.example.pb.common.RedisService;
import org.example.pb.dtos.PageResponseDto;
import org.example.pb.dtos.Tasks.*;
import org.example.pb.dtos.types.Status;
import org.example.pb.exceptions.ForbiddenException;
import org.example.pb.exceptions.NotFoundException;
import org.example.pb.modules.Goal;
import org.example.pb.modules.Milestone;
import org.example.pb.modules.Task;
import org.example.pb.modules.User;
import org.example.pb.repository.GoalRepository;
import org.example.pb.repository.MilestoneRepository;
import org.example.pb.repository.TaskRepository;
import org.example.pb.repository.UserRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import tools.jackson.core.type.TypeReference;

import java.util.Optional;
import java.util.UUID;

@Service
public class TaskServiceImpl implements TaskService{
    private final UserRepository userRepository;
    private final GoalRepository goalRepository;
    private final MilestoneRepository milestoneRepository;
    private final TaskRepository taskRepository;
    private final RedisService redisService;

    private String Base_Key="tasks";

    public TaskServiceImpl(UserRepository userRepository, GoalRepository goalRepository, MilestoneRepository milestoneRepository, TaskRepository taskRepository, RedisService redisService) {
        this.userRepository = userRepository;
        this.goalRepository = goalRepository;
        this.milestoneRepository = milestoneRepository;
        this.taskRepository = taskRepository;
        this.redisService = redisService;
    }

    @Override
    public GoalResponseDto createGoal(Long id, GoalRequestDto goalRequestDto) {
        User user=userRepository.findById(id).orElseThrow(()-> new NotFoundException("USER_NOT_FOUND"));
        Goal newGoal=new Goal();
        String key=String.format("%s/goals/goalId=%s",Base_Key,newGoal.getId());
        newGoal.setUser(user);
        newGoal.setTitle(goalRequestDto.getTitle());
        newGoal.setDescription(goalRequestDto.getDescription());
        newGoal.setCategory(goalRequestDto.getCategory());
        newGoal.setPriority(goalRequestDto.getPriority());
        newGoal.setStartDate(goalRequestDto.getStartDate());
        newGoal.setTargetDate(goalRequestDto.getTargetDate());
        goalRepository.save(newGoal);
        GoalResponseDto g= GoalResponseDto.toGoalResponseDto(newGoal);
        redisService.set(key,g);
        return g;

    }

    @Override
    public GoalResponseDto UpdateGoal(Long id, GoalRequestDto goalRequestDto) {
        Goal goal=goalRepository.findById(goalRequestDto.getId()).orElseThrow(()->new NotFoundException("GOAL_WITH_ID_NOT_FOUND"));
        if(!goal.getUser().getId().equals(id))throw new ForbiddenException("ACCESS_DENIED");
        String key=String.format("%s/goals/goalId=%s",Base_Key,goalRequestDto.getId());
        if(redisService.exists(key))redisService.delete(key);

        goal.setTitle(goalRequestDto.getTitle());
        goal.setDescription(goalRequestDto.getDescription());
        goal.setCategory(goalRequestDto.getCategory());
        goal.setPriority(goalRequestDto.getPriority());
        goal.setStartDate(goalRequestDto.getStartDate());
        goal.setTargetDate(goalRequestDto.getTargetDate());
        goal.setStatus(goalRequestDto.getStatus());

        goalRepository.save(goal);
        GoalResponseDto g= GoalResponseDto.toGoalResponseDto(goal);
        redisService.set(key,g);
        return  g;
    }

    @Override
    public String deleteGoal(Long id, UUID goalId) {
        String key=String.format("%s/goals/goalId=%s",Base_Key,goalId);
       Goal goal=goalRepository.findById(goalId).orElseThrow(()->new NotFoundException("GOAL_NOT_FOUND"));
       if(!goal.getUser().getId().equals(id))throw new ForbiddenException("ACCESS_DENIED");
       if(redisService.exists(key))redisService.delete(key);
       goalRepository.delete(goal);
       return "GOAL_DELETE_SUCCESSFULLY";
    }

    @Override
    public GoalResponseDto getGoalById(Long id, UUID goalId) {
        String key=String.format("%s/goals/goalId=%s",Base_Key,goalId);
        if(redisService.exists(key))return redisService.get(key, GoalResponseDto.class);

        Goal goal=goalRepository.findById(goalId).orElseThrow(()->new NotFoundException("GOAL_NOT_FOUND"));
        if(!goal.getUser().getId().equals(id))throw  new ForbiddenException("ACCESS_DENIED");

        GoalResponseDto g=  GoalResponseDto.toGoalResponseDto(goal);
        redisService.set(key,g);
        return g;
    }

    @Override
    public Page<GoalResponseDto> getAllGoal(Long id, Pageable pageable) {
        String key=String.format("%s/goals/userId=%s/allgoals/page=%s&size=%s",Base_Key,id,pageable.getPageNumber(),pageable.getPageSize());
        if(redisService.exists(key)){
            PageResponseDto<GoalResponseDto> cached = redisService.get(
                    key,
                    new TypeReference<PageResponseDto<GoalResponseDto>>() {}
            );

            if (cached != null) {
                return new PageImpl<>(cached.getContent(), pageable, cached.getTotalElements());
            }
        }
       Page<Goal> goals=goalRepository.findByUserId(id,pageable);
       Page<GoalResponseDto> g= goals.map(goal->GoalResponseDto.toGoalResponseDto(goal));
       PageResponseDto<GoalResponseDto> dtoToCache = PageResponseDto.from(g);
       redisService.set(key, dtoToCache);
       return g;
    }

    @Override
    public MilestoneResponseDto createMilestone(Long id, MilestoneRequestDto milestoneRequestDto) {
        Goal goal=goalRepository.findById(milestoneRequestDto.getGoalId()).orElseThrow(()->
                new NotFoundException("GOAL_NOT_FOUND"));
        if(!goal.getUser().getId().equals(id))throw  new ForbiddenException("ACCESS_DENIED");
        Milestone newMilestone = new Milestone();
        String key=String.format("%s/milestones/milestoneId=%s",Base_Key,newMilestone.getId());
        newMilestone.setUserId(id);
        newMilestone.setGoalId(milestoneRequestDto.getGoalId());
        newMilestone.setTitle(milestoneRequestDto.getTitle());
        newMilestone.setDescriptions(milestoneRequestDto.getDescriptions());
        newMilestone.setStartDate(milestoneRequestDto.getStartDate());
        newMilestone.setDueDate(milestoneRequestDto.getDueDate());
        newMilestone.setStatus(Status.NOT_STARTED);
        newMilestone.setPriority(milestoneRequestDto.getPriority());
        milestoneRepository.save(newMilestone);

        MilestoneResponseDto m= MilestoneResponseDto.toMilestoneResponseDto(newMilestone);
        redisService.set(key,m);
        return m;


    }

    @Override
    public TaskResponseDto createTask(Long id,TaskRequestDto taskRequestDto) {
        Milestone milestone=milestoneRepository.findById(taskRequestDto.getMilestoneId()).orElseThrow(()->
                new NotFoundException("MILESTONE_NOT_FOUND"));
        if(!milestone.getUserId().equals(id))throw new ForbiddenException("ACCESS_DENIED");
        Task task=new Task();
        String key=String.format("%s/tasks/taskId=%s",Base_Key,task.getId());
        task.setMilestone(milestone);
        task.setTitle(taskRequestDto.getTitle());
        task.setDescription(taskRequestDto.getDescriptions());
        task.setStartDate(taskRequestDto.getStartDate());
        task.setTargetDate(taskRequestDto.getTargetDate());

        taskRepository.save(task);
        TaskResponseDto t=  TaskResponseDto.toTaskResponseDto(task);
        redisService.set(key,t);
        return t;
    }

    @Override
    public Page<MilestoneResponseDto> getAllMilestone(Long id, UUID goalId, Pageable pageable) {
        Goal goal=goalRepository.findById(goalId).orElseThrow(()->new NotFoundException("GOAL_NOT_FOUND"));
        if(!goal.getUser().getId().equals(id))throw new ForbiddenException("ACCESS_DENIED");
       String key=String.format("%s/milestone/allMilestone/goalId=%s&page=%s&size=%s",Base_Key,goalId,pageable.getPageNumber(),pageable.getPageSize());
       if(redisService.exists(key)){
           PageResponseDto<MilestoneResponseDto> cached = redisService.get(
                   key,
                   new TypeReference<PageResponseDto<MilestoneResponseDto>>() {}
           );

           if (cached != null) {
               return new PageImpl<>(cached.getContent(), pageable, cached.getTotalElements());
           }
       }
       Page<Milestone> milestones=milestoneRepository.findByGoalId(goalId,pageable);
       Page<MilestoneResponseDto> m=milestones.map(milestone->MilestoneResponseDto.toMilestoneResponseDto(milestone));
       PageResponseDto<MilestoneResponseDto> dtoToCache=PageResponseDto.from(m);
       redisService.set(key,dtoToCache);
       return m;


    }

    @Override
    public MilestoneResponseDto getMilestoneById(Long id, UUID milestoneId) {
        String key=String.format("%s/milestone/milestoneId=%s",Base_Key,milestoneId);
        if(redisService.exists(key))return redisService.get(key, MilestoneResponseDto.class);
        Milestone milestone=milestoneRepository.findById(milestoneId).orElseThrow(()->new NotFoundException("MILESTONE_NOT_FOUND"));
        if(!milestone.getUserId().equals(id))throw new ForbiddenException("ACCESS_DENIED");
        MilestoneResponseDto m=MilestoneResponseDto.toMilestoneResponseDto(milestone);
        redisService.set(key,m);
        return m;
    }

    @Override
    public Page<TaskResponseDto> getAllTasks(Long id, UUID milestoneId, Pageable pageable) {
        Milestone milestone=milestoneRepository.findById(milestoneId).orElseThrow(()->new NotFoundException("MILESTONE_NOT_FOUND"));
        if(!milestone.getUserId().equals(id))throw new ForbiddenException("ACCESS_DENIED");
        String key=String.format("%s/tasks/allTasks/milestoneId=%s&page=%s&size=%s",
                Base_Key,milestoneId,
                pageable.getPageNumber(),pageable.getPageSize());
        if(redisService.exists(key)){
            PageResponseDto<TaskResponseDto> cached=redisService.get(
                    key,
                    new TypeReference<PageResponseDto<TaskResponseDto>>() {}
            );

            if(cached!=null)return new PageImpl<>(cached.getContent(),pageable,cached.getTotalElements());

        }
        Page<Task> tasks=taskRepository.findByMilestoneId(milestoneId,pageable);
        Page<TaskResponseDto> t=tasks.map(task->TaskResponseDto.toTaskResponseDto(task));
        PageResponseDto<TaskResponseDto> dtoToCache=PageResponseDto.from(t);
        redisService.set(key,dtoToCache);
        return t;

    }
}
