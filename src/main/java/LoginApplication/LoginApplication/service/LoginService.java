package LoginApplication.LoginApplication.service;

import LoginApplication.LoginApplication.dto.LoginDto;
import LoginApplication.LoginApplication.entity.UserEntity;
import LoginApplication.LoginApplication.repository.UserRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class LoginService {

    @Autowired
    private UserRepository userRepository;

    public String login(LoginDto dto) {

        UserEntity user = userRepository
                .findByUsername(dto.getUsername())
                .orElse(null);

        if (user != null &&
                user.getPassword().equals(dto.getPassword())) {

            return "Login Successful";
        }

        return "Invalid Username or Password";
    }
}
