package com.wap.board.service;

import com.wap.board.dto.UserDTO;
import com.wap.board.entity.UserEntity;
import com.wap.board.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
//@RequiredArgsConstructor
public class UserService {

  private final UserRepository userRepository;

  private final BCryptPasswordEncoder bCryptPasswordEncoder;

  public UserService(UserRepository userRepository, BCryptPasswordEncoder bCryptPasswordEncoder){

    this.userRepository = userRepository;
    this.bCryptPasswordEncoder =bCryptPasswordEncoder;
  }

  public void signup(UserDTO userDTO) {

      Long userid = userDTO.getUserid();
      String userLoginId = userDTO.getUserLoginId();
      String userLoginPassword = userDTO.getUserLoginPassword();
      String userEmail = userDTO.getUserEmail();
      String userNickname = userDTO.getUserNickname();


      boolean isExist = userRepository.existsByUserLoginId(userLoginId);
      if (isExist){
        return;// 이미 존재하는 아이디 입니다 라고 추후 변경예정
      }
      UserEntity userEntity = new UserEntity();

      userEntity.setUserid(userDTO.getUserid());
      userEntity.setUserLoginId(userDTO.getUserLoginId());
      userEntity.setUserLoginPassword(bCryptPasswordEncoder.encode(userDTO.getUserLoginPassword()));
      userEntity.setUserEmail(userDTO.getUserEmail());
      userEntity.setUserNickname(userDTO.getUserNickname());
      userEntity.setSignuptime(LocalDateTime.now());

      userRepository.save(userEntity);

  }


}
