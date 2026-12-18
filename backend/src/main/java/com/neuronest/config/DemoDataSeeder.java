package com.neuronest.config;

import com.neuronest.auth.entity.Role;
import com.neuronest.auth.entity.RoleName;
import com.neuronest.auth.entity.User;
import com.neuronest.auth.repository.RoleRepository;
import com.neuronest.auth.repository.UserRepository;
import com.neuronest.guardian.entity.GuardianRelationship;
import com.neuronest.guardian.repository.GuardianRelationshipRepository;
import com.neuronest.personalization.entity.UserProfile;
import com.neuronest.personalization.repository.UserProfileRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collections;

/**
 * Seeds the three demo accounts referenced on the login page (Learner, Guardian, Admin)
 * idempotently on application startup if they do not already exist.
 */
@Component
public class DemoDataSeeder implements CommandLineRunner {

    private static final Logger log = LoggerFactory.getLogger(DemoDataSeeder.class);

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final UserProfileRepository profileRepository;
    private final GuardianRelationshipRepository guardianRelationshipRepository;
    private final PasswordEncoder passwordEncoder;

    public DemoDataSeeder(
            UserRepository userRepository,
            RoleRepository roleRepository,
            UserProfileRepository profileRepository,
            GuardianRelationshipRepository guardianRelationshipRepository,
            PasswordEncoder passwordEncoder
    ) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.profileRepository = profileRepository;
        this.guardianRelationshipRepository = guardianRelationshipRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    @Transactional
    public void run(String... args) {
        User learner = seedUserIfMissing(
                "alex.learner@neuronest.dev",
                "NeuroNest2026!",
                "Alex Rivera",
                false,
                RoleName.ROLE_USER,
                "INDEPENDENT_LEARNERS"
        );

        User guardian = seedUserIfMissing(
                "sarah.parent@neuronest.dev",
                "NeuroNest2026!",
                "Sarah Rivera",
                false,
                RoleName.ROLE_PARENT_OR_GUARDIAN,
                "EVERYDAY_COMPANION"
        );

        seedUserIfMissing(
                "admin@neuronest.dev",
                "NeuroNestAdmin2026!",
                "NeuroNest Admin",
                false,
                RoleName.ROLE_ADMIN,
                "EVERYDAY_COMPANION"
        );

        if (guardian != null && learner != null
                && !guardianRelationshipRepository.existsByGuardianIdAndDependentId(guardian.getId(), learner.getId())) {
            guardianRelationshipRepository.save(new GuardianRelationship(guardian, learner, "PARENT"));
            log.info("Linked demo guardian {} to demo learner {}", guardian.getEmail(), learner.getEmail());
        }
    }

    private User seedUserIfMissing(
            String email,
            String rawPassword,
            String displayName,
            boolean isMinor,
            RoleName roleName,
            String presentationProfile
    ) {
        return userRepository.findByEmail(email).orElseGet(() -> {
            Role role = roleRepository.findByName(roleName)
                    .orElseGet(() -> roleRepository.save(new Role(roleName, roleName.name())));

            User user = new User(email, passwordEncoder.encode(rawPassword), displayName, isMinor);
            user.setAccountStatus("ACTIVE");
            user.setEmailVerified(true);
            user.setRoles(Collections.singleton(role));
            User savedUser = userRepository.saveAndFlush(user);

            UserProfile profile = new UserProfile(savedUser);
            profile.setUserId(null); // Ensure JPA persist() is used with @MapsId
            profile.setPresentationProfile(presentationProfile);
            profile.setOnboardingCompleted(true);
            profileRepository.save(profile);

            log.info("Seeded demo account: {} ({})", email, roleName.name());
            return savedUser;
        });
    }
}
