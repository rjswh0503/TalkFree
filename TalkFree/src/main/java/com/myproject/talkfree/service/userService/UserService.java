package com.myproject.talkfree.service.userService;


import com.myproject.talkfree.domain.userDomain.User;
import com.myproject.talkfree.dto.userDto.LoginRequest;
import com.myproject.talkfree.dto.userDto.SignupRequest;
import com.myproject.talkfree.repository.userRepository.UserRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;


    // 회원가입 로직
    @Transactional
    public void signUp(SignupRequest request) {
        if(userRepository.existByUserName(request.getUsername())) {
            throw new IllegalArgumentException("이미 존재하는 아이디입니다.");
        }

        String password = passwordEncoder.encode(request.getPassword());

        Long userCount = userRepository.count();
        String nickname = "익명" + (userCount + 1);

        User user  = User.builder()
                .username(request.getUsername())
                .password(password)
                .nickname(nickname)
                .build();
        userRepository.save(user);
    }


    //로그인 로직
    public User login(LoginRequest request) {

        User user = userRepository.findByUsername(request.getUsername())
                .orElseThrow(() -> new IllegalArgumentException("존재하지 않는 아이디입니다."));


        if(!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new IllegalArgumentException("비밀번호가 일치하지 않습니다.");
        }

        return user;
    }




}
