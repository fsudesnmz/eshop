package com.proje.eshop.service;

import com.proje.eshop.entity.User;
import com.proje.eshop.repository.UserRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

/**
 * Spring Security giriş sırasında "bu e-postaya sahip kullanıcıyı getir" diye
 * bu sınıfı çağırır. Kullanıcıyı MySQL'den biz yükleriz.
 */
@Service
public class CustomUserDetailsService implements UserDetailsService {

    private final UserRepository userRepository;

    public CustomUserDetailsService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("Kullanıcı bulunamadı: " + email));

        // Entity'mizin adı da User olduğu için Spring'inkini tam adıyla yazıyoruz.
        return org.springframework.security.core.userdetails.User
                .withUsername(user.getEmail())
                .password(user.getPassword())      // veritabanındaki BCrypt hash
                .roles(user.getRole().name())      // "ROLE_" öneki otomatik eklenir
                .build();
    }
}
