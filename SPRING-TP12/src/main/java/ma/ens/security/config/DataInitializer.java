package ma.ens.security.config;

import ma.ens.security.entities.Role;
import ma.ens.security.entities.User;
import ma.ens.security.repositories.RoleRepository;
import ma.ens.security.repositories.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * Initialise des données de test au démarrage de l'application :
 * - Rôles ADMIN et USER
 * - Un utilisateur "admin" / mot de passe "1234" avec le rôle ADMIN
 * - Un utilisateur "user" / mot de passe "1234" avec le rôle USER
 *
 * Comme spring.jpa.hibernate.ddl-auto=create recrée les tables à chaque
 * démarrage, ces données doivent être réinsérées à chaque lancement.
 */
@Component
public class DataInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;

    public DataInitializer(UserRepository userRepository,
                            RoleRepository roleRepository,
                            PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {
        Role adminRole = roleRepository.save(new Role(null, "ROLE_ADMIN"));
        Role userRole = roleRepository.save(new Role(null, "ROLE_USER"));

        User admin = new User();
        admin.setUsername("admin");
        admin.setPassword(passwordEncoder.encode("1234"));
        admin.setActive(true);
        admin.setRoles(List.of(adminRole));
        userRepository.save(admin);

        User user = new User();
        user.setUsername("user");
        user.setPassword(passwordEncoder.encode("1234"));
        user.setActive(true);
        user.setRoles(List.of(userRole));
        userRepository.save(user);

        System.out.println("=== Utilisateurs de test créés ===");
        System.out.println("admin / 1234 (ROLE_ADMIN)");
        System.out.println("user  / 1234 (ROLE_USER)");
    }
}
