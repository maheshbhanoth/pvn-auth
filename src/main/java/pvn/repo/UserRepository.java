package pvn.repo;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import pvn.entity.RoleType;
import pvn.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {

	// It prevents NullPointerException when fetching users.
	Optional<User> findByUsername(String username);

	Optional<User> findByEmail(String email);

	boolean existsByEmail(String email);

	List<User> findByRole(RoleType role);

}
