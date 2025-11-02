package com.yotube.jwt.service.impl;


import com.yotube.jwt.entity.Role;
import com.yotube.jwt.entity.User;
import com.yotube.jwt.repo.RoleRepo;
import com.yotube.jwt.repo.UserRepo;

import com.yotube.jwt.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.Set;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepo userRepo;

    @Autowired
    private RoleRepo roleRepo;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public User createUser(User user) {

        Role role = roleRepo.findById("user").get();
Set<Role> roles = new HashSet<>();
roles.add(role);
user.setRole(roles);
user.setPassword(getEncodePassword(user.getPassword()));
        return userRepo.save(user);
    }

    @Override
    public void initRolesAndUser() {
        Role adminRole = new Role();
        adminRole.setRoleName("admin");
        adminRole.setRoleDescription("admin role");
        roleRepo.save(adminRole);

        Role userRole = new Role();
        userRole.setRoleName("user");
        userRole.setRoleDescription("user role");
        roleRepo.save(userRole);


        User adminUser = new User();
        adminUser.setUserName("admin");
        adminUser.setFirsName("admin");
        adminUser.setLastName("admin");
        adminUser.setPassword(getEncodePassword("1234"));
        Set<Role> adminRoles = new HashSet<>();
        adminRoles.add(adminRole);
        adminUser.setRole(adminRoles);
        userRepo.save(adminUser);


//        User user = new User();
//        user.setUserName("Touhid");
//        user.setFirsName("Touhid");
//        user.setLastName("Rahman");
//        user.setPassword(getEncodePassword("1234"));
//        Set<Role> userRoles = new HashSet<>();
//        userRoles.add(userRole);
//        user.setRole(userRoles);
//        userRepo.save(user);
//
    }

    public String getEncodePassword(String password){
        return passwordEncoder.encode(password);
    }
}
