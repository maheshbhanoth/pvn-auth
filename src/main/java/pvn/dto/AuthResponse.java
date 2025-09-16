package pvn.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Response containing JWT token after successful login")
public class AuthResponse {

	@Schema(description = "JWT token", example = "eyJhbGciOiJIUzI1NiJ9...")
	private String token;
	
	private String accessToken;
	
	private String refreshTocken;

	public String getToken() {
		return token;
	}

	public void setToken(String token) {
		this.token = token;
	}

	public String getAccessToken() {
		return accessToken;
	}

	public void setAccessToken(String accessToken) {
		this.accessToken = accessToken;
	}

	public String getRefreshTocken() {
		return refreshTocken;
	}

	public void setRefreshTocken(String refreshTocken) {
		this.refreshTocken = refreshTocken;
	}

	public AuthResponse(String token) {
		super();
		this.token = token;
	}

	public AuthResponse(String accessToken, String refreshTocken) {
		super();
		this.accessToken = accessToken;
		this.refreshTocken = refreshTocken;
	}

}
