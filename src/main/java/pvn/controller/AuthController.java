package pvn.controller;

import java.util.Map;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import pvn.dto.AuthResponse;
import pvn.dto.LoginRequest;
import pvn.entity.RegisterRequest;
import pvn.entity.User;
import pvn.repo.UserRepository;
import pvn.service.AuthService;
import pvn.service.TokenBlacklist;
import pvn.service.UserDetailsServiceImpl;
import pvn.util.JWTUtil;

@CrossOrigin("*")
@Validated
@RestController
@RequestMapping("/users")
@Tag(name = "Authentication")
public class AuthController {

	@Autowired
	private AuthService authService;

	@Autowired
	private UserRepository userRepository;

	@Autowired
	private PasswordEncoder passwordEncoder;
	
	@Autowired
	private UserDetailsServiceImpl userDetailsService;
	
	@Autowired
	private TokenBlacklist tokenBlacklist;


	@Autowired
	private JWTUtil jwtUtil;
	
	private static final Logger logger = LoggerFactory.getLogger(AuthController.class);

	@Tag(name = "Authentication", description = "Login and registration APIs")
	@Operation(summary = "Register a new user", description = "Creates user and returns status")
	@PostMapping("/register")
	public ResponseEntity<String> registerUser(@Valid @RequestBody RegisterRequest request) {
		try {
			logger.info("Incoming registration request for email: {}", request.getEmail());
			String response = authService.registerUser(request);
			return ResponseEntity.status(HttpStatus.CREATED).body(response);
		} catch (RuntimeException e) {
			logger.warn("Registration failed: {}", e.getMessage());
			return ResponseEntity.badRequest().body(e.getMessage());
		}
	}

	// User Login
	@Tag(name = "Authentication", description = "Login and registration APIs")
	@Operation(summary = "Register a new user", description = "Creates user and returns status")
	@PostMapping("/login")
	public ResponseEntity<?> login(@Valid @RequestBody LoginRequest loginRequest) {
		logger.info("🔍 Logger active in AuthController");
		logger.info("Login attempt for username: {}", loginRequest.getUsername());

		Optional<User> userOptional = userRepository.findByUsername(loginRequest.getUsername());
		if (userOptional.isPresent()) {
			User user = userOptional.get();

			if (passwordEncoder.matches(loginRequest.getPassword(), user.getPassword())) {
				String accessToken=jwtUtil.generateAccessToken(user.getUsername());
				String refreshToken=jwtUtil.generateRefreshToken(user.getUsername());
				logger.info("Login successfull for user {}", user.getUsername());
				return ResponseEntity.ok(new AuthResponse(accessToken, refreshToken));
			} else {
				logger.warn("Incorrect password for username: {}", loginRequest.getUsername());
			}
		} else {
			logger.warn("Username not found: {}", loginRequest.getUsername());
		}
		throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid username or password");
	}
	
	@PostMapping("/refresh-token")
	@Operation(summary = "Refresh access token", description = "Returns new access token using valid refresh token")
	public ResponseEntity<?> refreshToken(@RequestBody Map<String, String> request) {
	    String refreshToken = request.get("refreshToken");

	    try {
	        String username = jwtUtil.extractUsername(refreshToken);
	        UserDetails userDetails = userDetailsService.loadUserByUsername(username);

	        if (jwtUtil.validateToken(refreshToken, userDetails)) {
	            String newAccessToken = jwtUtil.generateAccessToken(username);
	            return ResponseEntity.ok(new AuthResponse(newAccessToken, refreshToken));
	        } else {
	            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid or expired refresh token");
	        }

	    } catch (Exception e) {
	        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Token error: " + e.getMessage());
	    }
	}
	
	@Operation(summary = "Get user profile", description = "Returns profile info for logged-in user")
	@SecurityRequirement(name = "bearerAuth")  // This signals JWT is needed
	@GetMapping("/profile")
	public ResponseEntity<String> getUserProfile(Authentication authentication){
	    if (authentication == null) {
	        return ResponseEntity.status(HttpStatus.FORBIDDEN)
	            .body("Authentication missing — please include a valid token.");
	    }
	    String username = authentication.getName();
	    return ResponseEntity.ok("Welcome, " + username + "! this is your profile.");
	}
	
	@Operation(summary = "Logout user", description = "Invalidates current token for future use")
	public ResponseEntity<String> logout(Authentication authentication, HttpServletRequest request){
		String authHeader=request.getHeader("Authorization");
		
		if(authHeader != null && authHeader.startsWith("Bearer ")) {
			String token=authHeader.substring(7); //Extract Jwt
			tokenBlacklist.blacklistToken(token);
			
			return ResponseEntity.ok("token has been invalidated. you are logged out");
		}else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Missing or Invalid Authorization header");
		}
	}

}












