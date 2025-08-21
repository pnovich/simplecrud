package com.example.poc_demo.service;

import com.example.poc_demo.model.User;
import com.example.poc_demo.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserService implements UserDetailsService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder; // Injected from AppConfig

    @Override
    public UserDetails loadUserByUsername(String uid) throws UsernameNotFoundException {
        return userRepository.findByUid(uid)
                .orElseThrow(() -> new UsernameNotFoundException("User not found with UID: " + uid));
    }

    public User createUser(User user) {
        if (userRepository.existsByUid(user.getUid())) {
            throw new RuntimeException("User with UID already exists: " + user.getUid());
        }
        if (userRepository.existsByName(user.getName())) {
            throw new RuntimeException("User with name already exists: " + user.getName());
        }

        user.setPassword(passwordEncoder.encode(user.getPassword()));
        return userRepository.save(user);
    }

    public Optional<User> getUserByUid(String uid) {
        return userRepository.findByUid(uid);
    }

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public boolean validateUserCredentials(String uid, String rawPassword) {
        Optional<User> user = userRepository.findByUid(uid);
        return user.isPresent() && passwordEncoder.matches(rawPassword, user.get().getPassword());
    }
}