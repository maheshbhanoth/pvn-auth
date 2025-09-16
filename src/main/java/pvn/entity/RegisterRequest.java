package pvn.entity;

import java.util.Set;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Schema(description = "Request payload for user registration")
public class RegisterRequest {

	@Schema(description = "Username of the user", example = "mahesh123")
	@NotBlank(message = "Username is required")
	@Size(min = 3, max = 50, message = "Username must be between 3 and 50 characters")
	private String username;

	@Schema(description = "Email address", example = "mahesh@example.com")
	@NotBlank(message = "email is required")
	@Email(message = "Invalid email format")
	private String email;

	@Schema(description = "Password", example = "StrongPass123")
	@NotBlank(message = "Password is required")
	@Size(min = 6, message = "Password must be atleast 6 characters")
	private String password;

	@Schema(description = "User role", example = "TEACHER")
	private Set<RoleType> roles;

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public Set<RoleType> getRoles() {
		return roles;
	}

	public void setRoles(Set<RoleType> roles) {
		this.roles = roles;
	}

	public RegisterRequest(
			@NotBlank(message = "Username is required") @Size(min = 3, max = 50, message = "Username must be between 3 and 50 characters") String username,
			@NotBlank(message = "email is required") @Email(message = "Invalid email format") String email,
			@NotBlank(message = "Password is required") @Size(min = 6, message = "Password must be atleast 6 characters") String password,
			Set<RoleType> roles) {
		super();
		this.username = username;
		this.email = email;
		this.password = password;
		this.roles = roles;
	}

	@Override
	public String toString() {
		return "RegisterRequest [username=" + username + ", email=" + email + ", password=" + password + ", roles="
				+ roles + "]";
	}

	public RegisterRequest() {
		super();
	}

}