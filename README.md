# Sıfırdan Spring Boot (Türkçe) – Ders Kaynak Kodları

Opendart Akademi canlı Java + Spring Boot eğitiminin YouTube'daki ders videolarının kaynak kodları.
Eğitmen: İbrahim Gökyar

- YouTube oynatma listesi (Java'dan Spring Boot'a: Sıfırdan Backend): https://www.youtube.com/playlist?list=PLNSLFAwuvZdY
- Tam kurs videosu (tek parça): https://www.youtube.com/watch?v=ElrkGEL06nU
- Canlı eğitim: https://www.opendart.com/egitimler/Java/java-spring-boot-egitimi
- YouTube kanalı: https://www.youtube.com/@opendart (İngilizce: https://www.youtube.com/@opendartacademy)

## Klasörler

| Klasör | İçerik |
|---|---|
| `java-temelleri/bolum01` … `bolum25` | Sıfırdan Spring Boot #1–#25 (Java temelleri: sınıf, nesne, kalıtım, interface, abstract class, constructor, composition, diziler, ArrayList) |
| `springboot-proje` | Sıfırdan Spring Boot #26–#46: Spring Initializr, Maven, PostgreSQL, Entity, JpaRepository, Service katmanı, REST Controller (GET/POST, @PathVariable) |

## Spring Boot projesini çalıştırmak

Gerekenler: JDK 21+, Maven 3.9+, PostgreSQL.

1. PostgreSQL'de `springbootders` adında bir veritabanı oluştur.
2. `springboot-proje/src/main/resources/application.properties` içindeki kullanıcı adı ve şifreyi kendi bilgilerinle değiştir.
3. Çalıştır:

```bash
cd springboot-proje
mvn spring-boot:run
```

4. Dene:

```bash
# kayıt ekle (Bölüm 44)
curl -X POST http://localhost:8080/project -H "Content-Type: application/json" -d "{\"projectCode\":\"P1\",\"projectName\":\"Ilk proje\"}"
# hepsini listele (Bölüm 41)
curl http://localhost:8080/allprojects
# tek kayıt (Bölüm 46)
curl http://localhost:8080/projects/1
```

Testler veritabanı gerektirmez (bellekte H2): `mvn test`

## Bölüm – dosya eşleşmesi (Spring Boot Dersleri)

| # | Bölüm | İlgili dosya |
|---|---|---|
| 26 | Spring Initializr ile İlk Spring Boot Projesi | pom.xml, SpringbootprojeApplication.java |
| 27 | Maven Nedir? pom.xml ve Bağımlılık Yönetimi | pom.xml |
| 28 | Spring Boot Projesini Eclipse'e Aktarmak | pom.xml |
| 29 | pom.xml'e Bağımlılık Eklemek: mvnrepository | pom.xml |
| 30 | Dış Kütüphane Ekleyince Gelen Maven Hataları | pom.xml |
| 31 | application.properties ile PostgreSQL Bağlantısı | application.properties |
| 32 | REST ve Dağıtık Mimari: Controller Katmanı | controller/ProjectController.java |
| 33 | Web Server ve Application Server: Tomcat | - |
| 34 | İlişkisel Veritabanı ve NoSQL | - |
| 35 | ORM Nedir? Hibernate ve JPA | entity/Project.java |
| 36 | Katmanlı Mimari, JSON ve REST API | - |
| 37 | Entity Sınıfı: @Entity ve Jakarta | entity/Project.java |
| 38 | @Id, @GeneratedValue ve Kolonlar | entity/Project.java |
| 39 | JpaRepository ve ddl-auto | repository/IProjectRepository.java |
| 40 | İlk Controller: Projeleri Getir | controller/ProjectController.java |
| 41 | @GetMapping ile Tarayıcıda JSON | controller/ProjectController.java |
| 42 | JpaRepository'nin Arkasındaki Proxy | repository/IProjectRepository.java |
| 43 | Postman ile API Testi | controller/ProjectController.java |
| 44 | @PostMapping ve @RequestBody ile Kayıt Ekleme | controller/ProjectController.java |
| 45 | Service Katmanı: Interface ve ServiceImpl | service/impl/ProjectServiceImpl.java |
| 46 | @PathVariable ile Tek Kayıt Getirmek | controller/ProjectController.java |

Not: Videolardaki canlı derste kullanılan paket ve tablo adları bu depoda sadeleştirilmiştir; kodun mantığı derslerle aynıdır.

## Lisans

MIT – dilediğin gibi kullanabilirsin.
