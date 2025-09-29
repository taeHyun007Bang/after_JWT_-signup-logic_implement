package com.wap.board.controller;

import com.wap.board.dto.UserDTO;
import com.wap.board.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
@RequiredArgsConstructor
@RequestMapping("/board")

public class UserController {
  private final UserService userService;

  @GetMapping("/login")
  public String loginForm() {
	return "login";
  }

    @PostMapping("/login")
  public String login(@ModelAttribute UserDTO userDTO){
    return "login";
  }

  @GetMapping("/signup")
  public String signupForm() {
	return "signup";
  }

  @PostMapping("/signup")
  public String save(@ModelAttribute UserDTO userDTO) {
    userService.signup(userDTO);
	return "login";
  }
}
