Sosyal Medya Projesi
Java Swing ile geliştirilmiş basit bir sosyal medya masaüstü uygulaması. Uygulama içinde kullanıcı oluşturma, profil görüntüleme, arkadaş ekleme/çıkarma, community oluşturma ve takip etme gibi temel sosyal medya işlemleri yapılabiliyor.

Özellikler
Yeni kullanıcı hesabı oluşturma
Public / private hesap ayarı
Profil duvar yazısını düzenleme
Arkadaş ekleme ve arkadaş silme
Kullanıcı engelleme / engel kaldırma
Community oluşturma, takip etme ve ayrılma
Kullanıcı ve community arama
Farklı hesaplar arasında geçiş yapma
Kullanılan Teknolojiler
Java
Java Swing
JUnit 5
IntelliJ IDEA GUI Designer (.form dosyaları)

Nasıl Çalıştırılır?
Projede pom.xml veya build.gradle bulunmadığı için en kolay yöntem projeyi IntelliJ IDEA ile açmaktır.

Projeyi IntelliJ IDEA ile açın.
SosyalMedya/src/SosyalMedya/Main.java dosyasını çalıştırın.
Uygulama masaüstü penceresi olarak açılacaktır.
Testler
test/SosyalMedya/BuilderTest.java dosyasında Builder sınıfı için temel JUnit testleri bulunuyor. Bu testlerde:

hesap oluşturma
yaş, cinsiyet ve ikon kontrolü
private hesap kontrolü
community oluşturma
community üye ekleme / silme
senaryoları doğrulanıyor.

Notlar
Uygulama açıldığında Main.java içinde örnek kullanıcılar ve bir örnek community oluşturuluyor.
Arayüz dosyalarının bir kısmı IntelliJ GUI Designer ile hazırlanmış durumda.
