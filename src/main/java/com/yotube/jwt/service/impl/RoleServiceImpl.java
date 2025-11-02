package com.yotube.jwt.service.impl;

import com.yotube.jwt.entity.Role;
import com.yotube.jwt.repo.RoleRepo;
import com.yotube.jwt.service.RoleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class RoleServiceImpl implements RoleService {

    @Autowired
    private RoleRepo roleRepo;

    @Override
    public Role createRole(Role role) {
        return roleRepo.save(role);
    }
}
