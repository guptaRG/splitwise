package service.user;

import entity.UserEntity;
import repository.inmemory.UserRepository;

public class UserServiceImplV1 implements UserService {
    private final UserRepository userRepository;

    public UserServiceImplV1(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public UserEntity create(String name, String mobile, String email) {
        return userRepository.save(new UserEntity(name, email, mobile));
    }
}
