package com.proje.eshop.entity;

import jakarta.persistence.*;

/** Müşterinin teslimat adresi. Sipariş oluştururken seçilecek. */
@Entity
@Table(name = "addresses")
public class Address extends BaseEntity {

    @Column(nullable = false, length = 50)
    private String title;        // Ev, İş vb.

    @Column(nullable = false, length = 50)
    private String city;

    @Column(nullable = false, length = 50)
    private String district;

    @Column(nullable = false, length = 255)
    private String fullAddress;

    // Birçok adres -> bir müşteri. "customer_id" yabancı anahtar sütunu oluşur.
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "customer_id", nullable = false)
    private Customer customer;

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }

    public String getDistrict() { return district; }
    public void setDistrict(String district) { this.district = district; }

    public String getFullAddress() { return fullAddress; }
    public void setFullAddress(String fullAddress) { this.fullAddress = fullAddress; }

    public Customer getCustomer() { return customer; }
    public void setCustomer(Customer customer) { this.customer = customer; }

    // NOT: toString() içinde customer'ı yazdırmayın, sonsuz döngü olur.
}
