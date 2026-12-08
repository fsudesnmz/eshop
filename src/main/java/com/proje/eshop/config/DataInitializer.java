package com.proje.eshop.config;

import com.proje.eshop.entity.Address;
import com.proje.eshop.entity.Admin;
import com.proje.eshop.entity.Customer;
import com.proje.eshop.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

/**
 * Uygulama her açıldığında çalışır. Admin ve örnek müşteri yoksa oluşturur.
 * (Kayıt zaten varsa dokunmaz, yani tekrar tekrar eklemez.)
 *
 * DİKKAT: Bu şifreler yalnızca geliştirme içindir.
 */
@Component
public class DataInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public DataInitializer(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {
        if (!userRepository.existsByEmail("admin@eshop.com")) {
            Admin admin = new Admin();
            admin.setFirstName("Sistem");
            admin.setLastName("Yöneticisi");
            admin.setEmail("admin@eshop.com");
            admin.setPassword(passwordEncoder.encode("admin123"));
            userRepository.save(admin);
        }

        if (!userRepository.existsByEmail("musteri@eshop.com")) {
            Customer customer = new Customer();
            customer.setFirstName("Örnek");
            customer.setLastName("Müşteri");
            customer.setEmail("musteri@eshop.com");
            customer.setPhone("05550000000");
            customer.setPassword(passwordEncoder.encode("musteri123"));

            Address address = new Address();
            address.setTitle("Ev");
            address.setCity("Kırklareli");
            address.setDistrict("Merkez");
            address.setFullAddress("Örnek Mah. Deneme Sok. No:1");
            customer.addAddress(address);   // cascade sayesinde adres de kaydedilir

            userRepository.save(customer);
        }
    }
}
