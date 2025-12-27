package com.examly.springapp.service;

import com.examly.springapp.model.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface UserService {

    User addUser(User user);

    List<User> getAllUsers();

    Page<User> getAllUsers(Pageable pageable);

    User getUserById(Long id);

    User updateUser(Long id, User user);
}
