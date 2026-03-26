# 📊 Kurumsal Anket Yönetim Sistemi (Survey Management System)

Bu proje, Java ve Microsoft SQL Server kullanılarak geliştirilmiş, nesne yönelimli programlama (OOP) prensiplerine ve kurumsal yazılım mimarilerine sıkı sıkıya bağlı kalınarak tasarlanmış kapsamlı bir anket yönetim platformudur.

Projeyi üniversitemin nesne tabanlı programalam dersi final ödevi olarak yazdım.

### 🏗️ Mimari ve Tasarım Desenleri (Design Patterns)
Sistem baştan sona 3 Katmanlı Mimari kullanılarak inşa edilmiştir:
- **Kullanıcı Arayüzü (UI):** KonsolArayuzu.java ile kullanıcı etkileşimlerinin yönetildiği katman.
- **İş Mantığı (BLL):** AnketYoneticisi.java ve AnketCevapYoneticisi.java ile iş kurallarının ve raporlama mantığının işletildiği katman.
- **Veri Erişim (DAL / DAO):** Veritabanı işlemlerinin nesne modellerinden tamamen izole edildiği katman.

**Kullanılan Tasarım Desenleri:**
- **DAO (Data Access Object):** SoruDAO, KullaniciDAO gibi sınıflarla veritabanı CRUD işlemleri soyutlanmıştır.
- **Singleton Pattern:** VeritabaniBaglantiYoneticisi.java üzerinden veritabanı bağlantısı tekilleştirilmiş ve bellek yönetimi optimize edilmiştir.

### 🚀 Öne Çıkan Özellikler
- **Sağlam OOP Altyapısı:** TemelVarlik.java abstract sınıfı ile ID ve tarih gibi veriler diğer sınıflara miras bırakılmış, Raporlanabilir.java interface'i ile Abstraction sağlanmıştır.
- **Özel Hata Yönetimi (Custom Exceptions):** Sistemin kırılganlığını önlemek için AnketBulunamadiException ve GecersizIslemException gibi özel hata sınıfları yazılmıştır.
- **Dinamik Raporlama:** Sistemde toplanan anket verileri anlık olarak HTML, CSV ve TXT formatlarında raporlanabilmektedir.
- **Güvenli Veritabanı İşlemleri:** JDBC üzerinden PreparedStatement kullanılarak SQL Injection saldırılarına karşı güvenlik sağlanmıştır. (Ayrıca sistem, veritabanı bağlantısı koptuğunda simülasyon modunda çalışmaya devam edebilecek şekilde tasarlanmıştır).

### 🛠️ Teknolojiler
- **Dil:** Java (JDK)
- **Veritabanı:** Microsoft SQL Server
- **Kütüphaneler:** JDBC (Java Database Connectivity)

### 🎮 Nasıl Çalıştırılır?
1. Repoyu klonlayın: "git clone https://github.com/Yexsea/Anket-Yonetim-Sistemi.git"
2. SQL Server üzerinde "AnketSistemi" adında bir veritabanı oluşturun.
3. "VeritabaniBaglantiYoneticisi.java" içindeki veritabanı kullanıcı adı ve şifresini kendi yerel ayarlarınıza göre güncelleyin.
4. "AnaUygulama.java" dosyasını çalıştırarak sistemi başlatın.
