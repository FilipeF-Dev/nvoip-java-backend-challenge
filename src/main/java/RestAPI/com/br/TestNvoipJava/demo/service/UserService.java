package RestAPI.com.br.TestNvoipJava.demo.service;

import RestAPI.com.br.TestNvoipJava.demo.database.model.UserModel;
import RestAPI.com.br.TestNvoipJava.demo.database.repository.UserRepository;
import RestAPI.com.br.TestNvoipJava.demo.domain.dto.CreateUserResponseDTO;
import RestAPI.com.br.TestNvoipJava.demo.domain.dto.LoginRequestDTO;
import RestAPI.com.br.TestNvoipJava.demo.domain.dto.LoginResponseDTO;
import RestAPI.com.br.TestNvoipJava.demo.domain.dto.LoginUserDataDTO;
import RestAPI.com.br.TestNvoipJava.demo.domain.dto.UserDTO;
import RestAPI.com.br.TestNvoipJava.demo.exception.BadRequestException;
import RestAPI.com.br.TestNvoipJava.demo.exception.UnauthorizedException;
import RestAPI.com.br.TestNvoipJava.demo.utils.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    @Transactional
    public CreateUserResponseDTO createUser(UserDTO userDTO) {
        if (userRepository.existsByEmail(userDTO.getEmail())) {
            throw new BadRequestException("Email ja cadastrado.");
        }

        UserModel userModel = new UserModel();
        userModel.setName(userDTO.getName());
        userModel.setEmail(userDTO.getEmail());
        userModel.setPassword(passwordEncoder.encode(userDTO.getPassword()));

        UserModel createdUser = userRepository.save(userModel);

        return toCreateUserResponseDTO(createdUser);
    }

    @Transactional(readOnly = true)
    public LoginResponseDTO login(LoginRequestDTO loginRequestDTO) {
        UserModel userModel = userRepository.findByEmail(loginRequestDTO.getEmail())
                .orElseThrow(() -> new UnauthorizedException("Usuario ou senha incorretos."));

        if (!passwordEncoder.matches(loginRequestDTO.getPassword(), userModel.getPassword())) {
            throw new UnauthorizedException("Usuario ou senha incorretos.");
        }

        String token = jwtUtil.generateToken(userModel.getEmail());

        LoginResponseDTO loginResponseDTO = new LoginResponseDTO();
        loginResponseDTO.setToken(token);
        loginResponseDTO.setUser(toLoginUserDataDTO(userModel));

        return loginResponseDTO;
    }

    private CreateUserResponseDTO toCreateUserResponseDTO(UserModel userModel) {
        CreateUserResponseDTO createUserResponseDTO = new CreateUserResponseDTO();
        createUserResponseDTO.setId(userModel.getId());
        createUserResponseDTO.setName(userModel.getName());
        createUserResponseDTO.setEmail(userModel.getEmail());

        return createUserResponseDTO;
    }

    private LoginUserDataDTO toLoginUserDataDTO(UserModel userModel) {
        LoginUserDataDTO loginUserDataDTO = new LoginUserDataDTO();
        loginUserDataDTO.setId(userModel.getId());
        loginUserDataDTO.setName(userModel.getName());
        loginUserDataDTO.setEmail(userModel.getEmail());

        return loginUserDataDTO;
    }
}
