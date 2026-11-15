package com.nay.task_manager.service;

import com.nay.task_manager.dto.UserCreateDto;
import com.nay.task_manager.dto.UserDto;
import com.nay.task_manager.mapper.TaskMapper;
import com.nay.task_manager.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import static com.nay.task_manager.mapper.TaskMapper.fromUserToDto;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    public UserDto createUser(UserCreateDto userCreateDto) {
        return fromUserToDto(userRepository.save(TaskMapper.fromDtoToUser(userCreateDto)));
    }
}
