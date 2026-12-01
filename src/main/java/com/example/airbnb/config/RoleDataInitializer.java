package com.example.airbnb.config;

import com.example.airbnb.model.Role;
import com.example.airbnb.model.User;
import com.example.airbnb.repository.RoleRepository;
import com.example.airbnb.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.Set;

@Component
public class RoleDataInitializer implements CommandLineRunner {
    public static final String ROLE_USER = "ROLE_USER";
    public static final String ROLE_ADMIN = "ROLE_ADMIN";

    private final RoleRepository roleRepository;
    private final UserRepository userRepository;

    public RoleDataInitializer(RoleRepository roleRepository, UserRepository userRepository) {
        this.roleRepository = roleRepository;
        this.userRepository = userRepository;
    }

    @Override
    @Transactional
    public void run(String... args) {
        Role userRole = ensureRole(ROLE_USER);
        ensureRole(ROLE_ADMIN);

        for (User user : userRepository.findAll()) {
            Set<Role> roles = user.getRoles();
            if (roles == null || roles.isEmpty()) {
                Set<Role> newRoles = new HashSet<>();
                newRoles.add(userRole);
                user.setRoles(newRoles);
                userRepository.save(user);
            }
        }
    }

    private Role ensureRole(String name) {
        Role role = roleRepository.findByName(name);
        if (role == null) {
            role = new Role();
            role.setName(name);
            role = roleRepository.save(role);
        }
        return role;
    }
}
