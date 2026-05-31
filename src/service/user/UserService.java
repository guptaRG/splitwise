package service.user;

import entity.UserEntity;

public interface UserService {
    UserEntity create(String name, String mobile, String email);
}