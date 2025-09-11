package org.example.mapper;

import org.example.dto.TaskResponse;
import org.example.entity.Task;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

@Component
public class TaskMapper {
    private final ModelMapper modelMapper;

    public TaskMapper(ModelMapper modelMapper){
        this.modelMapper = modelMapper;
    }

    public TaskResponse mapToResponse(Task task){ return modelMapper.map(task, TaskResponse.class); }

}
