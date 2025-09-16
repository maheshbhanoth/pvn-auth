package pvn.entity;

import com.fasterxml.jackson.annotation.JsonCreator;

public enum RoleType {

	ADMIN, TEACHER, STUDENT, PARENT;
	
	@JsonCreator
	public static RoleType fromString(String key) {
		return key == null ? null : RoleType.valueOf(key.toUpperCase());
	}
}
