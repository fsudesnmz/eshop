package com.proje.eshop.entity;

import com.proje.eshop.enums.Role;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

/** Yönetici: ürün, kategori, stok ve sipariş süreçlerini yönetir. */
@Entity
@DiscriminatorValue("ADMIN")
public class Admin extends User {

    @Override
    public Role getRole() {
        return Role.ADMIN;
    }
}
