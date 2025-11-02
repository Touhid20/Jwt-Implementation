package com.yotube.jwt.repo;

import com.yotube.jwt.entity.Role;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RoleRepo extends JpaRepository<Role, String> {
}
