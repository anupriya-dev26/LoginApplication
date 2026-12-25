package LoginApplication.LoginApplication.controller;

import LoginApplication.LoginApplication.dto.LoginDto;
import LoginApplication.LoginApplication.service.LoginService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/login")
@CrossOrigin(origins = "http://localhost:5173")
public class LoginController {

    @Autowired
    private LoginService loginService;

    @PostMapping
    public String login(@RequestBody LoginDto dto) {

        return loginService.login(dto);
    }
}
