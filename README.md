# NovaShop

## Proje Hakkında

NovaShop, kullanıcı kimlik doğrulama ve ürün yönetimi özelliklerine sahip bir e-ticaret/mağaza yönetim sistemi. Spring Boot tabanlı REST API uygulamasıdır.

### Amaç

Kullanıcıların kayıt olabildiği, giriş yapabildiği ve ürünleri yönetebildiği bir sistem sunmak. JWT tabanlı kimlik doğrulama ile güvenli bir API altyapısı oluşturmak.

### Temel İşlevler

- **Kullanıcı Kaydı:** Yeni kullanıcılar kayıt olabilir (username, email, telefon, adres bilgileri)
- **Kullanıcı Girişi:** Kullanıcılar giriş yaparak sistemde oturum açabilir
- **Ürün Yönetimi:** Ürün ekleme, güncelleme, silme ve listeleme işlemleri
- **Şifre Değiştirme:** Kullanıcılar şifrelerini değiştirebilir
- **Refresh Token:** Access token süresi dolunca yeni token alabilme

### Mevcut Proje Kapsamı

- Spring Boot 4.0.5 tabanlı REST API
- Spring Security ile kimlik doğrulama
- JWT (JSON Web Token) tabanlı token yönetimi
- PostgreSQL veritabanı
- JPA/Hibernate ORM
- Swagger/OpenAPI dokümantasyonu

### Kullanılan Teknolojiler

- Java 17
- Spring Boot 4.0.5
- Spring Security
- JPA/Hibernate
- PostgreSQL
- JWT (io.jsonwebtoken)
- MapStruct
- Lombok
- SpringDoc OpenAPI

### API Endpointleri

- `/api/v1/auth/register` - Kullanıcı kayıt
- `/api/v1/auth/login` - Kullanıcı giriş
- `/api/v1/auth/refresh-token` - Refresh token ile yeni access token
- `/api/v1/auth/change-password` - Şifre değiştirme
- `/api/v1/users/{username}` - Kullanıcı bilgisi
- `/api/v1/users/me` - Mevcut kullanıcı bilgisi
- `/api/v1/products` - Ürün listeleme
- `/api/v1/products/{id}` - Ürün detayı

### Güvenlik

- JWT tabanlı stateless authentication
- Access token (1 saat) ve Refresh token (10 saat)
- Endpoint bazlı yetkilendirme
- BCrypt şifreleme

### Test Altyapısı

- Unit testler (JUnit 5, Mockito, AssertJ)
- ProductService testleri
- AuthServiceImpl testleri
- Spring Boot context yükleme testi

### Notlar

- Admin paneli henüz tamamlanmamış
- Refresh token invalidasyon mekanizması henüz eklenmemiş
- Rate limiting henüz uygulanmamış
