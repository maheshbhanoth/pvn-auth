package pvn.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import pvn.entity.RegisterRequest;
import pvn.entity.RoleType;
import pvn.entity.User;
import pvn.repo.UserRepository;

@Service
public class AuthService {

    @Autowired
    private UserRepository userRepo;

    @Autowired
    private PasswordEncoder passwordEncoder;
    
	private static final Logger log= LoggerFactory.getLogger(AuthService.class);

    public String registerUser(RegisterRequest request) {
        log.info("Attempting registration for email: {}", request.getEmail());

        if (userRepo.existsByEmail(request.getEmail())) {
            log.warn("Email is already registered: {}", request.getEmail());
            return "Email is already in use!";
        }

        RoleType assignedRole = RoleType.STUDENT; // Default

        if (request.getRoles() != null && !request.getRoles().isEmpty()) {
            assignedRole = request.getRoles().iterator().next();
            log.info("Assigning requested role: {}", assignedRole);
        } else {
            log.info("No role provided. Using default role: STUDENT");
        }

        User user = new User();
        user.setUsername(request.getUsername());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole(assignedRole);

        userRepo.save(user);
        log.info("Successfully registered user: {}", user.getUsername());

        return "User registered successfully!";
    }
}