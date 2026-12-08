package com.proje.eshop.entity;

import com.proje.eshop.enums.Role;
import jakarta.persistence.*;

/**
 * ABSTRACT CLASS #2 (BaseEntity'den sonra).
 * Müşteri ve yönetici için ortak alanları ve ortak davranışı tanımlar.
 *
 * Kalıtım stratejisi SINGLE_TABLE: Customer ve Admin tek bir "users" tablosunda
 * tutulur, hangi sınıfa ait olduğu "user_type" sütunundan anlaşılır.
 */
@Entity
@Table(name = "users")
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "user_type", discriminatorType = DiscriminatorType.STRING)
public abstract class User extends BaseEntity {

    @Column(nullable = false, length = 50)
    private String firstName;

    @Column(nullable = false, length = 50)
    private String lastName;

    @Column(nullable = false, unique = true, length = 100)
    private String email;

    // BCrypt hash'i 60 karakterdir; düz şifre ASLA burada tutulmaz.
    @Column(nullable = false, length = 100)
    private String password;

    @Column(length = 20)
    private String phone;

    /**
     * Soyut metot: her alt sınıf kendi rolünü söyler.
     * Veritabanında sütun değildir, user_type sütunu zaten bu bilgiyi taşır.
     */
    public abstract Role getRole();

    /** Ortak (somut) davranış: tüm kullanıcı türleri için aynı. */
    public String getFullName() {
        return firstName + " " + lastName;
    }

    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }

    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
}
