package pvn.config;

import org.springframework.boot.CommandLineRunner; 
import org.springframework.stereotype.Component;
import pvn.entity.Role;
import pvn.entity.RoleType;
import pvn.repo.RoleRepository;

@Component
public class RoleSeeder implements CommandLineRunner {

    private final RoleRepository roleRepo;

    public RoleSeeder(RoleRepository roleRepo) {
        this.roleRepo = roleRepo;
    }

    @Override
    public void run(String... args) throws Exception {
        for (RoleType roleType : RoleType.values()) {
            roleRepo.findByName(roleType).orElseGet(() -> {
                Role role = new Role();
                role.setName(roleType);
                return roleRepo.save(role);
            });
        }
    }
}
