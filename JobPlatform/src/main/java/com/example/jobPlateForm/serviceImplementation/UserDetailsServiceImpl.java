
package com.example.jobPlateForm.serviceImplementation;

import java.util.ArrayList;
import java.util.List;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import com.example.jobPlateForm.entity.User;
import com.example.jobPlateForm.repository.UserRepository;

@Service
public class UserDetailsServiceImpl implements UserDetailsService {

    private final PasswordEncoder passwordEncoder;

	private UserRepository userRepository;

	public UserDetailsServiceImpl(UserRepository userRepository, PasswordEncoder passwordEncoder) {
		this.userRepository = userRepository;
		this.passwordEncoder = passwordEncoder;
	}

	@Override
	public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {

		User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                    new UsernameNotFoundException("User not found: " + email)
                );
		List<GrantedAuthority> authorities = new ArrayList<>();

		authorities.add(new SimpleGrantedAuthority("ROLE_" + user.getRole().name()));

		return new org.springframework.security.core.userdetails.User(user.getEmail(), user.getPassword(),
				authorities);
	}
	
	public void resetPassword(String email, String newPassword) {

		User user = userRepository.findByEmail(email).orElseThrow(() -> new RuntimeException("User not found"));

		user.setPassword(passwordEncoder.encode(newPassword));
		userRepository.save(user);
	}

//    public String getEmailByUsername(String username) {
//        // assuming you have a UserRepository with a findByUsername method
//        Optional<User> user = userRepository.findByUsername(username);
//        return user.map(User::getEmail).orElse("");
//    }
//    public int getUserIdByUsername(String username) {
//        User user = userRepository.findByUsername(username).orElseThrow(() -> new RuntimeException("User Not Found"));
//
//        return user.getUserId();
//    }
}
