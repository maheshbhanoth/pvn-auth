package pvn.repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import pvn.entity.Role;
import pvn.entity.RoleType;

public interface RoleRepository extends JpaRepository<Role, Long> {

	Optional<Role> findByName(RoleType roleType);
	
}
