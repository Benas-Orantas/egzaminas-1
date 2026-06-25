package com.example.recipes.user;

import com.example.recipes.exception.EmailIsAlreadyInUseException;
import com.example.recipes.exception.ResourceNotFoundException;
import com.example.recipes.user.dto.UserUpdateRequest;
import com.example.recipes.user.entity.Role;
import com.example.recipes.user.entity.Users;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository users;
    private final PasswordEncoder encoder;

    public void register(String username, String email, String password) {
        if (users.findAll().isEmpty()) {
            Users admin = new Users();
            admin.setEmail("admin@gmail.com");
            admin.setUsername("admin");
            admin.setPassword(encoder.encode("admin"));
            admin.setRole(Role.valueOf("ROLE_ADMIN"));
            users.save(admin);
        }

        if (users.existsByEmail(email)) {
            throw new EmailIsAlreadyInUseException();
        }

        Users user = new Users();
        user.setUsername(username);
        user.setEmail(email);
        user.setPassword(encoder.encode(password));
        user.setRole(Role.ROLE_USER);

        users.save(user);
    }

    public Users login(String email, String password) {
        return users.findByEmail(email)
                .filter(u -> encoder.matches(password, u.getPassword()))
                .orElse(null);
    }

    public Users updateProfile(UserUpdateRequest updateRequest) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();

        if (auth == null || !auth.isAuthenticated()) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED);
        }

        String loggedInEmail = auth.getName();

        Users user = users.findByEmail(loggedInEmail)
                .orElseThrow(() -> new ResourceNotFoundException("User with email " + loggedInEmail));
        if(!encoder.matches(updateRequest.currentPassword(), user.getPassword())) {
            throw new BadCredentialsException("Wrong password");
        }

        user.setUsername(updateRequest.newUsername());
        user.setEmail(updateRequest.newEmail());
        user.setPassword(updateRequest.newPassword());
        return users.save(user);
    }

    public void deleteProfile(String password) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();

        if (auth == null || !auth.isAuthenticated()) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED);
        }

        String loggedInEmail = auth.getName();

        Users user = users.findByEmail(loggedInEmail)
                .orElseThrow(() -> new ResourceNotFoundException("User with email " + loggedInEmail));
        if(!encoder.matches(password, user.getPassword())) {
            throw new BadCredentialsException("Wrong password");
        }
        users.delete(user);
    }

    public Optional<Users> findByEmail(String email) {
        return users.findByEmail(email);
    }
}
