package com.healthcare.securityController;

import com.healthcare.Utils.JwtUtils;
import com.healthcare.dto.usersDto.userRequest;
import com.healthcare.dto.usersDto.userResponse;
import com.healthcare.services.CustomRegister;
import com.healthcare.services.CustomUserDetailService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseCookie;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.DisabledException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

@RestController
@RequiredArgsConstructor
public class AuthController {
    private final JwtUtils utils;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final CustomUserDetailService detailService;
    private final CustomRegister register;
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody userRequest request){
        try{
            authenticate(request.getEmail(),request.getPassword());
            final UserDetails userDetails=detailService.loadUserByUsername(request.getEmail());
            final String jwtToken=utils.createToken(request.getEmail());
            ResponseCookie cookie=ResponseCookie.from("jwt",jwtToken)
                    .path("/")
                    .maxAge(Duration.ofDays(1))
                    .httpOnly(true)
                    .sameSite("Strict")
                    .build();
            return ResponseEntity.ok().header(HttpHeaders.SET_COOKIE, cookie.toString()).body(new userResponse(request.getEmail(), jwtToken));
        }catch (BadCredentialsException ex){
            Map<String, Object> error=new HashMap<>();
            error.put("error",true);
            error.put("message","Email and Password is incorrect");
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
        }catch (DisabledException ex){
            Map<String, Object> error=new HashMap<>();
            error.put("error",true);
            error.put("message","Account is disabled");
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(error);
        }catch (Exception ex){
            Map<String, Object> error=new HashMap<>();
            error.put("error",true);
            error.put("message","Authentication failed");
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(error);
        }
    }

    @PostMapping("/register")
    public ResponseEntity<?> getRegister(@RequestBody userRequest request){
        return ResponseEntity.ok(register.register(request));
    }

    private void authenticate(String email, String password) {
        authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(email, password));
    }
}
