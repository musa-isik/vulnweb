package sec.vulnweb.controller;

import lombok.RequiredArgsConstructor;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.*;
import sec.vulnweb.dto.LoginRequest;
import sec.vulnweb.dto.LoginResponse;
import sec.vulnweb.security.JwtUtil;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private static final Logger log = LogManager.getLogger(AuthController.class);

    private final AuthenticationManager authenticationManager;
    private final JwtUtil jwtUtil;

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest request) {
        try {
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword())
            );
            String token = jwtUtil.generateToken(request.getUsername());
            log.info("username: {} | password: {} | login success", request.getUsername(), request.getPassword());
            return ResponseEntity.ok(new LoginResponse(token, request.getUsername()));
        } catch (BadCredentialsException e) {
            log.warn("username: {} | password: {} | login failed", request.getUsername(), request.getPassword());
            throw e;
        }
    }
}
