# Sosyal Medya Masaüstü Uygulaması

Java Swing kullanılarak geliştirilmiş, temel sosyal medya dinamiklerini (arkadaşlık, topluluklar, profil yönetimi) barındıran bir masaüstü uygulamasıdır.

## Özellikler

Uygulama, bir sosyal medya platformunda olması gereken temel fonksiyonları masaüstü ortamında sunar:

* **Kullanıcı Yönetimi:** Yeni hesap oluşturma ve farklı hesaplar arasında hızlı geçiş.
* **Gizlilik:** Hesabı Public (açık) veya Private (gizli) olarak ayarlayabilme.
* **Profil Özelleştirme:** Profil duvar yazısını (bio) anlık düzenleme.
* **Sosyal Etkileşim:** * Arkadaş ekleme ve listeden çıkarma.
    * Kullanıcı engelleme ve engelini kaldırma.
* **Topluluklar (Communities):** * Yeni topluluk oluşturma.
    * Toplulukları takip etme veya ayrılma.
* **Arama Fonksiyonu:** Kullanıcı ve topluluklar arasında dinamik arama.

## Kullanılan Teknolojiler

* **Dil:** Java
* **Arayüz:** Java Swing (IntelliJ IDEA GUI Designer - `.form` dosyaları)
* **Test:** JUnit 5
* **IDE:** IntelliJ IDEA

## Kurulum ve Çalıştırma

Projede Maven veya Gradle gibi bir yapılandırma aracı bulunmadığı için en sağlıklı çalıştırma yöntemi şudur:

1.  **Projeyi İndirin:** Depoyu klonlayın veya ZIP olarak indirin.
2.  **IDE ile Açın:** Proje klasörünü **IntelliJ IDEA** ile açın.
3.  **Kütüphaneleri Kontrol Edin:** Eğer JUnit kütüphanesi eksik görünürse, IntelliJ üzerinden projeye dahil edin.
4.  **Ana Dosyayı Çalıştırın:** * `SosyalMedya/src/SosyalMedya/Main.java` dosyasını bulun.
    * Sağ tıklayıp **Run 'Main'** seçeneğine tıklayın.

> **Not:** Uygulama başladığında, test edebilmeniz için `Main.java` içerisinde bazı örnek kullanıcılar ve topluluklar otomatik olarak oluşturulmaktadır.

## Testler

Uygulamanın temel mantığı JUnit 5 ile test edilmiştir. `test/SosyalMedya/BuilderTest.java` dosyası üzerinden aşağıdaki senaryoları doğrulayabilirsiniz:

- [x] Hesap oluşturma süreci
- [x] Yaş, cinsiyet ve ikon kontrolleri
- [x] Private hesap gizlilik doğrulamaları
- [x] Community oluşturma ve üye yönetimi (ekleme/silme)

##  Arayüz Hakkında Notlar

Arayüz bileşenlerinin bir kısmı IntelliJ'in `.form` dosyaları (GUI Designer) kullanılarak tasarlanmıştır. Tasarım üzerinde değişiklik yapmak isterseniz bu dosyaları IntelliJ üzerinden açmanız önerilir.

---
*Bu proje eğitim amaçlı geliştirilmiş bir Java Swing örneğidir.*
