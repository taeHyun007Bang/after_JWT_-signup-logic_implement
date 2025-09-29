package com.wap.board.repository;

import com.wap.board.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<UserEntity, Long> {
  Boolean existsByUserLoginId(String userLoginId);
}
