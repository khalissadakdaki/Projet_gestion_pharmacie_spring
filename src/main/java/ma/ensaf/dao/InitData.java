package ma.ensaf.dao;

import java.util.Set;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import ma.ensaf.model.Role;
import ma.ensaf.model.User;
import ma.ensaf.repository.RoleRepository;
import ma.ensaf.repository.UserRepository;

@Configuration // À activer pour initialiser la base, puis commenter après
public class InitData {

    @Bean
    CommandLineRunner init(RoleRepository roleRepo, UserRepository userRepo, PasswordEncoder encoder) {
        return args -> {
            // Vérifier si les rôles existent déjà
            if (roleRepo.count() == 0) {
                // Création des rôles
                Role roleAdmin = new Role();
                roleAdmin.setName("ADMIN");
                
                Role rolePharmacien = new Role();
                rolePharmacien.setName("PHARMACIEN");
                
                Role roleCaissier = new Role();
                roleCaissier.setName("CAISSIER");
                
                Role roleClient = new Role();
                roleClient.setName("CLIENT");

                roleRepo.save(roleAdmin);
                roleRepo.save(rolePharmacien);
                roleRepo.save(roleCaissier);
                roleRepo.save(roleClient);

                // Création des utilisateurs de test
                User admin = new User();
                admin.setUsername("admin");
                admin.setPassword(encoder.encode("admin123"));
                admin.setEnabled(true);
                admin.setRoles(Set.of(roleAdmin));

                User pharmacien = new User();
                pharmacien.setUsername("pharma");
                pharmacien.setPassword(encoder.encode("pharma123"));
                pharmacien.setEnabled(true);
                pharmacien.setRoles(Set.of(rolePharmacien));

                User caissier = new User();
                caissier.setUsername("caisse");
                caissier.setPassword(encoder.encode("caisse123"));
                caissier.setEnabled(true);
                caissier.setRoles(Set.of(roleCaissier));

                User client = new User();
                client.setUsername("client");
                client.setPassword(encoder.encode("client123"));
                client.setEnabled(true);
                client.setRoles(Set.of(roleClient));

                userRepo.save(admin);
                userRepo.save(pharmacien);
                userRepo.save(caissier);
                userRepo.save(client);

            }
        };
    }
}