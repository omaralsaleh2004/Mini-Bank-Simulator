package com.Omar.Mini_Bank_Simulator.controller;
import com.Omar.Mini_Bank_Simulator.dto.AuthResponse;
import com.Omar.Mini_Bank_Simulator.dto.LoginRequest;
import com.Omar.Mini_Bank_Simulator.exception.NotFoundException;
import com.Omar.Mini_Bank_Simulator.exception.UnauthorizedException;
import com.Omar.Mini_Bank_Simulator.model.Account;
import com.Omar.Mini_Bank_Simulator.model.User;
import com.Omar.Mini_Bank_Simulator.service.AccountService;
import com.Omar.Mini_Bank_Simulator.service.JwtService;
import com.Omar.Mini_Bank_Simulator.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {

    @Autowired
    private UserService userService;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtService jwtService;

    @Autowired
    AccountService accountService;

    @PostMapping("/register")
    public ResponseEntity<?> register (@RequestBody User user) {

        try {

            if(user.getFirstName() == null || user.getPassword() == null || user.getFirstName().isBlank() || user.getLastName().isBlank()) {
                throw new NotFoundException("Incorrect username or Password");
            }

            String token = jwtService.generateToken(user);

            userService.saveUser(user);

            Account account = accountService.createAccount(user);

            return ResponseEntity.ok(new AuthResponse(token));
        }

        catch (BadCredentialsException ex) {
            throw new UnauthorizedException(ex.getMessage());
        }

    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {

        try {

            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            request.email(),
                            request.password()
                    )
            );


            User user = userService.getUserByEmail(request.email());
            String token = jwtService.generateToken(user);

            return ResponseEntity.ok(new AuthResponse(token));

        } catch (BadCredentialsException ex) {
            throw new UnauthorizedException(ex.getMessage());
        }
    }

}
