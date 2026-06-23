package com.milktea.userrole.service;

import com.milktea.userrole.dto.RoleUpdateRequest;
import com.milktea.userrole.dto.UserResponse;
import com.milktea.userrole.entity.User;
import com.milktea.userrole.repository.UserRepository;
import jakarta.persistence.EntityNotFoundException;
import java.util.Set;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class UserService {

    private static final Set<String> ALLOWED_ROLES = Set.of(
            "ROLE_USER",
            "ROLE_STAFF",
            "ROLE_ADMIN"
    );

    private final UserRepository userRepository;

    @Transactional(readOnly = true)
    public UserResponse getCurrentUser(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new EntityNotFoundException("User not found"));
        return UserResponse.from(user);
    }

    @Transactional
    public UserResponse updateRole(Long id, RoleUpdateRequest request) {
        String role = normalizeRole(request.role());
        User user = userRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("User not found"));
        user.setRole(role);
        return UserResponse.from(user);
    }

    private String normalizeRole(String role) {
        String normalized = role.trim().toUpperCase();
        if (!normalized.startsWith("ROLE_")) {
            normalized = "ROLE_" + normalized;
        }
        if (!ALLOWED_ROLES.contains(normalized)) {
            throw new IllegalArgumentException("Role must be ROLE_USER, ROLE_STAFF, or ROLE_ADMIN");
        }
        return normalized;
    }
}
