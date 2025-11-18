package com.example.demo.init;

import com.example.demo.model.Role;
import com.example.demo.model.User;
import com.example.demo.repository.RoleRepository;
import com.example.demo.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class InitData implements CommandLineRunner {

    private final RoleRepository roleRepository;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public InitData(RoleRepository roleRepository, UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.roleRepository = roleRepository;
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) throws Exception {
       
        Role admin = roleRepository.findByName("ROLE_ADMIN").orElseGet(() -> roleRepository.save(new Role(null, "ROLE_ADMIN", null)));
        Role pharm = roleRepository.findByName("ROLE_PHARMACIEN").orElseGet(() -> roleRepository.save(new Role(null, "ROLE_PHARMACIEN", null)));
        Role caisse = roleRepository.findByName("ROLE_CAISSIER").orElseGet(() -> roleRepository.save(new Role(null, "ROLE_CAISSIER", null)));
        Role client = roleRepository.findByName("ROLE_CLIENT").orElseGet(() -> roleRepository.save(new Role(null, "ROLE_CLIENT", null)));

      
        createIfNotExists("admin", "admin123", admin);
        createIfNotExists("pharma", "pharma123", pharm);
        createIfNotExists("caisse", "caisse123", caisse);
        createIfNotExists("client", "client123", client);
    }

    private void createIfNotExists(String username, String rawPassword, Role role) {
        Optional<User> u = userRepository.findByUsername(username);
        if (u.isPresent()) return;

        User user = new User();
        user.setUsername(username);
        user.setPassword(passwordEncoder.encode(rawPassword));
        user.setEnabled(true);
        user.getRoles().add(role);
        userRepository.save(user);
    }
}
