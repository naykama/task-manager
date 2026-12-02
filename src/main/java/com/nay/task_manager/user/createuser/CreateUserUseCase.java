package com.nay.task_manager.user.createuser;

import com.nay.task_manager.user.UserEntity;
import com.nay.task_manager.user.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class CreateUserUseCase {

    private final UserRepository userRepository;

    @Transactional
    public CreateUserResponse execute(CreateUserRequest request) {
        UserEntity saved = userRepository.save(new UserEntity(null, request.name(), request.email()));
        return new CreateUserResponse(saved.getId(), saved.getName(), saved.getEmail());
    }
}
