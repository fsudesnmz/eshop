package com.proje.eshop.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.security.Principal;

/**
 * GEÇİCİ: Gün 2'de giriş ve rol kurallarını denemek için.
 * Gün 3'te gerçek sayfalar gelince bu dosya SİLİNECEK.
 */
@RestController
public class TempTestController {

    @GetMapping("/")
    public String home(Principal principal) {
        return principal == null
                ? "Giris yapilmadi. /login adresine gidin."
                : "Giris yapan: " + principal.getName();
    }

    @GetMapping("/admin/test")
    public String adminOnly() {
        return "Bu sayfayi sadece ADMIN gorebilir.";
    }

    @GetMapping("/profile/test")
    public String loggedIn(Principal principal) {
        return "Giris gerektiren sayfa. Kullanici: " + principal.getName();
    }
}
