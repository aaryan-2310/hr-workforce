package com.hrtech.workforce.security;

import com.hrtech.workforce.dto.LoginRequest;
import com.hrtech.workforce.dto.LoginResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

  private final JwtTokenProvider jwtTokenProvider;

  @PostMapping("/login")
  public LoginResponse login(@RequestBody LoginRequest request) {
    // TODO: validate credentials against UserDetailsService
    if ("admin".equals(request.username()) && "password".equals(request.password())) {
      return new LoginResponse(jwtTokenProvider.generate(request.username(), "ADMIN"));
    }
    throw new BadCredentialsException("Invalid credentials");
  }
}
