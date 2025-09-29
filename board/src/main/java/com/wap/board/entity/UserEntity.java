package com.wap.board.entity;

import com.wap.board.dto.UserDTO;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Setter
@Getter
@Table(name = "User_table")
public class UserEntity {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)//pk 가 자동으로 증가하게 함

  private Long userid;

  @Column(name = "userLoginId")
  private String userLoginId;

  @Column(name = "userLoginPassword")
  private String userLoginPassword;

  @Column(name = "userEmail")
  private String userEmail;

  @Column(name = "userNickname")
  private String userNickname;

  @CreationTimestamp
  @Column(updatable = false) //수정할때는 포함되지 않음
  private LocalDateTime signuptime;

  public static UserEntity toUserEntity(UserDTO userDTO){
    UserEntity userEntity = new UserEntity();

    userEntity.setUserLoginId(userDTO.getUserLoginId());
    userEntity.setUserLoginPassword(userDTO.getUserLoginPassword());
    userEntity.setUserNickname(userDTO.getUserNickname());
    userEntity.setUserEmail(userDTO.getUserEmail());
    return userEntity;
  }
}
