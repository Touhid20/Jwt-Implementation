package com.yotube.jwt.repo;

import com.yotube.jwt.entity.Role;
import com.yotube.jwt.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepo extends JpaRepository<User, String> {
}
