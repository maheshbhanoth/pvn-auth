package pvn.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;

@Schema(description = "Login payload for user authentication")
public class LoginRequest {

	@Schema(description = "username of the user", example="mahesh123")
	@NotBlank(message = "Username is required")
    private String username;

	@Schema(description = "Password of the user", example= "StrongPass123")
    @NotBlank(message = "Password is required")
    private String password;

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

}
