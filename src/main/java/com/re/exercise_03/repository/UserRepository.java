package com.re.exercise_03.repository;

import com.re.exercise_03.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    // Phương thức phục vụ việc truy vấn tài khoản lúc đăng nhập
    Optional<User> findByUsername(String username);
}
