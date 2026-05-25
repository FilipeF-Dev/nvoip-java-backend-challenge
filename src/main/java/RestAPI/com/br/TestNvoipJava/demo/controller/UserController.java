package RestAPI.com.br.TestNvoipJava.demo.controller;

import RestAPI.com.br.TestNvoipJava.demo.domain.dto.CreateUserResponseDTO;
import RestAPI.com.br.TestNvoipJava.demo.domain.dto.LoginRequestDTO;
import RestAPI.com.br.TestNvoipJava.demo.domain.dto.LoginResponseDTO;
import RestAPI.com.br.TestNvoipJava.demo.domain.dto.UserDTO;
import RestAPI.com.br.TestNvoipJava.demo.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    public CreateUserResponseDTO createUser(@Valid @RequestBody UserDTO userDto) {
        return userService.createUser(userDto);
    }

    @PostMapping("/login")
    @ResponseStatus(HttpStatus.OK)
    public LoginResponseDTO login(@Valid @RequestBody LoginRequestDTO loginRequestDTO) {
        return userService.login(loginRequestDTO);
    }
}
