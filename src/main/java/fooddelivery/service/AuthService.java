package fooddelivery.service;

import fooddelivery.entity.User;

import fooddelivery.repository.UserRepository;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.security.crypto.bcrypt.
        BCryptPasswordEncoder;

import org.springframework.stereotype.Service;

@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private BCryptPasswordEncoder passwordEncoder;

    @Autowired
    private JwtService jwtService;

    public String register(User user) {

        user.setPassword(

                passwordEncoder.encode(
                        user.getPassword()
                )
        );

        userRepository.save(user);

        return "User Registered";
    }

    public String login(
            String email,
            String password) {

        User user =
                userRepository.findByEmail(email);

        if(user == null) {

            return "User not found";
        }

        if(!passwordEncoder.matches(
                password,
                user.getPassword()
        )) {

            return "Invalid Password";
        }

        return jwtService.generateToken(email);
    }
}