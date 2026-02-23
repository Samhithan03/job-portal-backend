package com.jobportal.jobportal.service;

import com.jobportal.jobportal.model.User;
public interface UserService {
    User registerUser(User user);
    User loginUser(String email, String password);

}
