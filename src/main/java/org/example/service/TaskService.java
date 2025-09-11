package org.example.service;

import org.example.dto.TaskRequest;
import org.example.dto.TaskResponse;
import org.example.entity.Task;
import org.example.exception.ResourceNotFoundException;
import org.example.mapper.TaskMapper;
import org.example.repository.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskService {
    private final TaskRepository taskRepository;

    @Autowired
    private TaskMapper taskMapper;

    public TaskService(TaskRepository taskRepository){
        this.taskRepository = taskRepository;
    }

    public TaskResponse createTask(TaskRequest taskRequest){
        Task task = new Task();
        task.setTitle(taskRequest.getTitle());
        task.setDescription(taskRequest.getDescription());
        if(task.getStatus()!=null){
            task.setStatus(Task.Status.valueOf(taskRequest.getStatus()));
        }
        taskRepository.save(task);
        return taskMapper.mapToResponse(task);
    }

    public List<TaskResponse> getAllTasks(){
        return taskRepository.findAll().stream().map(task -> taskMapper.mapToResponse(task)).toList();
    }

    public TaskResponse getTask(Long id){
        Task task = taskRepository.findById(id).orElseThrow(()->new ResourceNotFoundException("Task not found"));
        return taskMapper.mapToResponse(task);
    }

    public TaskResponse updateTask(Long id, TaskRequest taskRequest){
        Task task = taskRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Task not found"));
        task.setTitle(taskRequest.getTitle());
        task.setDescription(taskRequest.getDescription());
        if(taskRequest.getStatus()!=null){
            task.setStatus(Task.Status.valueOf(taskRequest.getStatus()));
        }
        taskRepository.save(task);
        return taskMapper.mapToResponse(task);
    }

    public void deleteTask(Long id){
        if(!taskRepository.existsById(id)){
            throw new ResourceNotFoundException("Task now found");
        }
        taskRepository.deleteById(id);
    }
}
