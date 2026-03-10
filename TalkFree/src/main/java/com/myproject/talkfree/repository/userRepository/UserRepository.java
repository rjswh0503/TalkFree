package com.myproject.talkfree.repository.userRepository;

import com.myproject.talkfree.domain.userDomain.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {


     boolean existByUserName(String username);


     Optional<User> findByUsername(String username);
}
