package chnu.edu.websecurity26.user;

/*
  @author   nzon
  @project   web-security26
  @class  UserDetailsServiceImpl
  @version  1.0.0 
  @since 08/11/2026 - 10.31
*/

import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserDetailsServiceImpl implements UserDetailsService {

    private final UserRepository repository;
    private final PasswordEncoder passwordEncoder;

    @PostConstruct
    void init() {
        save("1", "John", "Smith", "john@mail.com", "admin", Role.ADMIN, true, false);
        save("2", "Tom", "Thompson", "tom@mail.com", "user", Role.USER, true, false);
        save("3", "Olena", "Keeper", "olena@mail.com", "superadmin", Role.SUPERADMIN, true, false);
        save("4", "Iryna", "Moss", "iryna@mail.com", "locked", Role.USER, true, true);
        save("5", "Pavlo", "Ant", "pavlo@mail.com", "closed", Role.USER, false, false);
    }

    private void save(String id, String firstName, String lastName, String email, String rawPassword,
                      Role role, boolean enabled, boolean accountLocked) {
        repository.save(User.builder()
                .id(id)
                .firstName(firstName)
                .lastName(lastName)
                .email(email)
                .password(passwordEncoder.encode(rawPassword))
                .enabled(enabled)
                .accountLocked(accountLocked)
                .roles(List.of(role))
                .build());
    }

    @Override
    @Transactional
    public UserDetails loadUserByUsername(String userEmail) throws UsernameNotFoundException {
        return repository.findByEmail(userEmail)
                .orElseThrow(() -> new UsernameNotFoundException("user not found"));
    }
}
