# Tasarım Desenleri ve Abstract Sınıflar (`PRJ-5` – E-Ticaret ve Sipariş Yönetim Sistemi)

Bu doküman, **Kırklareli Üniversitesi Yazılım Mühendisliği Bölümü – Yazılım Mimarisi ve Tasarımı** dönem projesi kapsamında geliştirilen **PRJ-5 E-Ticaret ve Sipariş Yönetim Sistemi**nde kullanılan tasarım desenlerini ve abstract sınıfları tanımlar.

---

## 1. Özet Tablo (6 Tasarım Deseni)

| # | Tasarım Deseni | Türü | Projedeki Karşılığı | Sorumlu | Çözdüğü Problem |
| :--- | :--- | :--- | :--- | :--- | :--- |
| 1 | **Singleton** | Zorunlu | `ConfigurationManager` (KDV oranı, kargo ücreti, stok eşiği) | Kişi A | Sistem genelindeki yapılandırma parametrelerinin tek bir merkezi örnek üzerinden tutarlı yönetilmesini sağlamak. |
| 2 | **Factory** | Zorunlu | `PaymentProcessorFactory` (Kredi Kartı, Havale, Kapıda Ödeme) | Kişi A | Ödeme yöntemine göre somut ödeme işleyicisi oluşturma mantığını istemci kodundan ayırmak. |
| 3 | **Observer** | Zorunlu | `OrderStatusSubject`, `OrderObserver`, `StockObserver`, `NotificationObserver`, `AuditLogObserver` | Kişi B | Sipariş durumu değiştiğinde veya iptal edildiğinde stok düşme/iade, bildirim ve denetim kaydı işlemlerini gevşek bağlı (loose coupling) tetiklemek. |
| 4 | **State** | Zorunlu | `OrderState` arayüzü, 6 somut durum sınıfı ve `OrderStateFactory` | Kişi B | Siparişin mevcut durumuna (ör. *Oluşturuldu*, *Onaylandı*, *Hazırlanıyor*, *Kargoya Verildi*, *Teslim Edildi*, *İptal Edildi*) göre geçerli işlemleri ve geçiş kurallarını `if/else` karmaşası olmadan yönetmek; *Teslim Edildi* veya *İptal Edildi* gibi son durumlardan uygunsuz geçişleri engellemek. |
| 5 | **Strategy** | Ek Desen 1 | `DiscountStrategy` (`NoDiscount`, `PercentageDiscount` vb.) | Kişi A | Farklı indirim hesaplama kurallarını birbirinin yerine kolayca seçilebilir ve genişletilebilir biçimde kapsüllemek. |
| 6 | **Builder** | Ek Desen 2 | `OrderBuilder` | Kişi B | Sipariş nesnesini (müşteri, teslimat adresi, sepet kalemleri, tutar/indirim/durum bilgileri) adım adım, okunaklı ve tutarlı biçimde oluşturmak. |

---

## 2. Desenlerin Detaylı Açıklamaları

### 2.1. Singleton – `ConfigurationManager` (Kişi A)
* **Amaç ve Uygulama Noktası:** KDV, kargo ücreti ve stok eşiği gibi uygulama geneli ayarların tek bir örnek (`instance`) üzerinden yönetilmesini sağlar.
* **Çözdüğü Problem:** Farklı servislerde veya hesaplamalarda sabit/ayar değerlerinin dağınık tanımlanmasını ve tutarsızlık oluşmasını önler.
* **Desen Olmasaydı Ne Olurdu?** Her sınıfta veya servis metodunda farklı sabitler ya da tekrarlayan ayar okuma kodları oluşur, tek bir kural değişikliğinde birden fazla yeri güncellemek gerekirdi.

### 2.2. Factory – `PaymentProcessorFactory` (Kişi A)
* **Amaç ve Uygulama Noktası:** Seçilen ödeme türüne (Kredi Kartı, Havale, Kapıda Ödeme) göre ilgili ödeme işleyicisini üretir.
* **Çözdüğü Problem:** Sipariş/ödeme akışının somut ödeme sınıflarına doğrudan bağımlı olmasını engeller ve yeni ödeme yöntemi eklemeyi kolaylaştırır.
* **Desen Olmasaydı Ne Olurdu?** Ödeme başlatılan her yerde somut sınıflar doğrudan çağrılır veya yaygın `if-else` / `switch` blokları çoğalırdı.

### 2.3. Observer – Sipariş Olayları ve Gözlemciler (Kişi B)
* **Amaç ve Uygulama Noktası:** Sipariş oluşturma, durum güncelleme ve iptal olaylarında `OrderStatusSubject` üzerinden kayıtlı gözlemcileri (`StockObserver`, `NotificationObserver`, `AuditLogObserver`) bilgilendirir.
* **Çözdüğü Problem:** Sipariş yaşam döngüsü ile stok güncelleme/iptalde stok iadesi, kayıt/bildirim ve denetim loglama gibi yan etkileri birbirinden ayırır.
* **Desen Olmasaydı Ne Olurdu?** Sipariş servisi içinde stok düşme, stok geri yükleme, bildirim kaydı ve loglama kodları iç içe geçer; yeni bir gözlemci eklemek ana akışı bozma riski taşırdı.

### 2.4. State – `OrderState` ve Durum Geçişleri (Kişi B)
* **Amaç ve Uygulama Noktası:** Siparişin 6 temel durumuna karşılık gelen durum sınıfları ve `OrderStateFactory` ile geçerli geçişleri yönetir; geçersiz geçişlerde `InvalidStateTransitionException` üretir.
* **Çözdüğü Problem:** Sipariş durumuna bağlı davranış ve geçiş kurallarını merkezi ve doğrulanabilir hale getirir; teslim edilmiş veya iptal edilmiş siparişlerin uygunsuz durumlara geçmesini engeller.
* **Desen Olmasaydı Ne Olurdu?** Her işlemde durum kontrolü için karmaşık ve hataya açık koşul zincirleri yazılır, kural ihlalleri kolayca sızabilirdi.

### 2.5. Strategy – `DiscountStrategy` (Kişi A)
* **Amaç ve Uygulama Noktası:** İndirim hesaplama algoritmalarını ortak bir strateji arayüzü altında toplar (`NoDiscount`, `PercentageDiscount`).
* **Çözdüğü Problem:** Tutar hesaplama mantığını değiştirmeden farklı indirim stratejilerini uygulamayı sağlar.
* **Desen Olmasaydı Ne Olurdu?** İndirim türleri arttıkça fiyat hesaplayan sınıflarda koşul blokları büyür ve bakım zorlaşırdı.

### 2.6. Builder – `OrderBuilder` (Kişi B)
* **Amaç ve Uygulama Noktası:** Sipariş oluşturulurken gerekli alanların ve kalemlerin kontrollü, okunaklı biçimde bir araya getirilmesini sağlar.
* **Çözdüğü Problem:** Birden fazla alan ve ilişkili kalem içeren `Order` nesnesinin kurulumunu düzenli ve hatasız hale getirir.
* **Desen Olmasaydı Ne Olurdu?** Çok parametreli kurucular veya dağınık alan atamaları nedeniyle eksik ya da tutarsız sipariş nesneleri üretilme riski doğardı.

---

## 3. Abstract Sınıflar (Abstract Classes)

| Abstract Sınıf | Sorumlu | Ortak Özellik / Davranış | Somut Alt Sınıflar / Kullanım Yeri |
| :--- | :--- | :--- | :--- |
| `BaseEntity` | Kişi B | Ortak `id`, `createdAt`, `updatedAt` alanları ve yaşam döngüsü (`@PrePersist`, `@PreUpdate`) zaman damgaları | `Category`, `Product`, `Order`, `OrderItem`, `Address` vb. entity sınıfları |
| `User` | Kişi A | Ortak kullanıcı kimlik/kimlik doğrulama ve profil alanları/davranışları | `Customer`, `Admin` |
| `PaymentProcessor` | Kişi A | Ödeme işleme için ortak sözleşme ve paylaşılan temel yapı/davranış | Kredi Kartı, Havale, Kapıda Ödeme somut işleyicileri |