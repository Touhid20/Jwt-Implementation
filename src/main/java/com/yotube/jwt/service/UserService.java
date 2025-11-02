package com.yotube.jwt.service;

import com.yotube.jwt.entity.User;

public interface UserService {

    public User createUser(User user);


    public void initRolesAndUser();

}
