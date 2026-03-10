package com.myproject.talkfree.controller.userController;


import com.myproject.talkfree.domain.userDomain.User;
import com.myproject.talkfree.dto.userDto.LoginRequest;
import com.myproject.talkfree.dto.userDto.SignupRequest;
import com.myproject.talkfree.service.userService.UserService;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/auth")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;



    //회원가입 요청 Post
    @PostMapping("/signup")
    public ResponseEntity<String> signup(@RequestBody SignupRequest request) {
        userService.signUp(request);
        return ResponseEntity.ok("회원가입 성공");
    }

    //로그인 요청 Post
    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody LoginRequest request, HttpSession session) {

        User user  = userService.login(request);
        session.setAttribute("loginUser",user);
        return ResponseEntity.ok("로그인 성공 " + "loginUser");

    }


    //로그아웃 요청 Post
    @PostMapping("/logout")
    public ResponseEntity<String> logout(HttpSession session){
        session.invalidate();
        return ResponseEntity.ok("로그아웃 성공");
    }



}
