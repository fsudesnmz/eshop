package com.proje.eshop.entity;

import com.proje.eshop.enums.Role;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

/** Müşteri: ürün alır, sipariş verir, birden fazla adresi olabilir. */
@Entity
@DiscriminatorValue("CUSTOMER")
public class Customer extends User {

    // mappedBy: ilişkinin sahibi Address.customer alanıdır (yabancı anahtar orada).
    // cascade ALL: müşteri kaydedilince adresleri de kaydedilir.
    // orphanRemoval: listeden çıkarılan adres veritabanından da silinir.
    @OneToMany(mappedBy = "customer", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Address> addresses = new ArrayList<>();

    @Override
    public Role getRole() {
        return Role.CUSTOMER;
    }

    // İki yönlü ilişkiyi her zaman iki taraftan birden güncelle.
    public void addAddress(Address address) {
        addresses.add(address);
        address.setCustomer(this);
    }

    public void removeAddress(Address address) {
        addresses.remove(address);
        address.setCustomer(null);
    }

    public List<Address> getAddresses() { return addresses; }
}
