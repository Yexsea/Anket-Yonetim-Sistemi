# 📊 Kurumsal Anket Yönetim Sistemi (Survey Management System)

[🇹🇷 Türkçe](#-türkçe) · [🇬🇧 English](#-english)

[![License: MIT](https://img.shields.io/badge/License-MIT-green?style=flat-square)](LICENSE)
![Java](https://img.shields.io/badge/Java-17%2B-ED8B00?style=flat-square&logo=openjdk&logoColor=white)
![SQL Server](https://img.shields.io/badge/Microsoft%20SQL%20Server-CC2927?style=flat-square&logo=microsoftsqlserver&logoColor=white)
![JDBC](https://img.shields.io/badge/JDBC-PreparedStatement-007396?style=flat-square)

---

## 🇹🇷 Türkçe

Java ve Microsoft SQL Server kullanılarak geliştirilmiş, nesne yönelimli programlama (OOP) prensiplerine ve 3 katmanlı kurumsal yazılım mimarisine bağlı kalınarak tasarlanmış konsol tabanlı anket yönetim platformu. Üniversitenin **Nesne Tabanlı Programlama** dersi final projesi kapsamında geliştirilmiştir.

### 🏗️ Mimari ve Tasarım Desenleri

```mermaid
flowchart LR
    UI["Kullanıcı Arayüzü (UI)<br/>KonsolArayuzu"] --> BLL["İş Mantığı (BLL)<br/>AnketYoneticisi<br/>AnketCevapYoneticisi"]
    BLL --> DAO["Veri Erişim (DAO)<br/>AnketDAO · SoruDAO · CevapDAO<br/>KategoriDAO · KullaniciDAO"]
    DAO --> DBM["Singleton Bağlantı Yöneticisi<br/>VeritabaniBaglantiYoneticisi"]
    DBM -->|JDBC Bağlantısı Aktif| SQL[("Microsoft SQL Server<br/>AnketSistemi")]
    DBM -.->|Sürücü / Sunucu Yoksa| SIM["Çevrimdışı Simülasyon Modu<br/>Örnek Bellek İçi Veriler"]
```

Sistem baştan sona **3 Katmanlı Mimari (3-Tier Architecture)** ile inşa edilmiştir:

- **Kullanıcı Arayüzü (UI):** `KonsolArayuzu.java` ile menü akışlarının ve kullanıcı etkileşimlerinin yönetildiği katman.
- **İş Mantığı (BLL):** `AnketYoneticisi.java` ve `AnketCevapYoneticisi.java` ile iş kurallarının, doğrulamaların ve raporlama mantığının işletildiği katman.
- **Veri Erişim (DAL / DAO):** `AnketDAO`, `SoruDAO`, `CevapDAO`, `KategoriDAO` ve `KullaniciDAO` sınıflarıyla SQL sorgularının nesne modellerinden izole edildiği katman.

**Kullanılan Tasarım Desenleri:**
- **DAO (Data Access Object):** Veritabanı CRUD operasyonları her varlık için bağımsız DAO sınıflarında soyutlanmıştır.
- **Singleton Pattern:** `VeritabaniBaglantiYoneticisi.java` üzerinden bağlantı yapılandırması tekilleştirilmiştir.

### 🚀 Öne Çıkan Özellikler

- **OOP Altyapısı:** `TemelVarlik.java` soyut (abstract) sınıfı ile kimlik ve zaman damgası alanları alt sınıflara miras bırakılmış; `Raporlanabilir.java` arayüzü (interface) ile çok biçimli raporlama soyutlaması sağlanmıştır.
- **Özel İstisna Sınıfları:** `AnketBulunamadiException` ve `GecersizIslemException` ile iş kuralı hataları kontrollü biçimde modellenmiştir.
- **Çoklu Formatta Raporlama:** Toplanan anket verileri **TXT**, **CSV** ve **HTML** formatlarında üretilebilir.
- **Güvenli Veritabanı İşlemleri ve Simülasyon Modu:** JDBC `PreparedStatement` kullanımıyla SQL Injection riski önlenmiştir. SQL Server bağlantısı veya JDBC sürücüsü bulunmadığında sistem otomatik olarak **simülasyon moduna** geçerek örnek verilerle çalışmaya devam eder.

### ⚙️ Kurulum ve Çalıştırma

#### 1. Veritabanı Hazırlığı (İsteğe Bağlı)

SQL Server kullanmak istiyorsanız `sql/schema.sql` betiğini çalıştırarak `AnketSistemi` veritabanını, tabloları ve örnek verileri oluşturun:

```bash
sqlcmd -S localhost -E -i sql/schema.sql
```

Bağlantı bilgilerini ortam değişkenleriyle tanımlayın (tanımlanmazsa varsayılan yerel ayarlar kullanılır; sunucuya ulaşılamazsa uygulama simülasyon modunda açılır):

| Ortam Değişkeni | Varsayılan Değer | Açıklama |
|---|---|---|
| `ANKET_DB_URL` | `jdbc:sqlserver://localhost:1433;databaseName=AnketSistemi;encrypt=true;trustServerCertificate=true` | JDBC bağlantı adresi |
| `ANKET_DB_USER` | `anket_user` | SQL Server kullanıcı adı |
| `ANKET_DB_PASS` | *(boş)* | SQL Server parolası |

PowerShell örneği:

```powershell
$env:ANKET_DB_URL  = "jdbc:sqlserver://localhost:1433;databaseName=AnketSistemi;encrypt=true;trustServerCertificate=true"
$env:ANKET_DB_USER = "anket_user"
$env:ANKET_DB_PASS = "GucluParola123!"
```

#### 2. Derleme ve Başlatma

Projeyi NetBeans / Apache Ant ile veya doğrudan `javac` üzerinden derleyip çalıştırabilirsiniz (SQL Server bağlantısı için `mssql-jdbc` JAR dosyasını `-cp` parametresine ekleyin; eklenmezse simülasyon modu devreye girer):

```bash
# Derleme (UTF-8)
javac -encoding UTF-8 -d out $(find src -name "*.java")

# Çalıştırma (Simülasyon modu veya mssql-jdbc sürücüsü ile)
java -cp "out:mssql-jdbc.jar" anketsistemi.AnaUygulama
```

Windows PowerShell üzerinde:

```powershell
javac -encoding UTF-8 -d out (Get-ChildItem -Recurse src -Filter *.java | ForEach-Object FullName)
java -cp "out;mssql-jdbc.jar" anketsistemi.AnaUygulama
```

---

## 🇬🇧 English

A console-based survey management platform built with **Java** and **Microsoft SQL Server**, following strict Object-Oriented Programming (OOP) principles and a clean **3-Tier Enterprise Architecture**. Originally developed as a final project for an university Object-Oriented Programming course.

### 🏗️ Architecture & Design Patterns

- **Presentation Layer (UI):** `KonsolArayuzu.java` manages interactive console menus, authentication, survey creation, response collection, and result viewing.
- **Business Logic Layer (BLL):** `AnketYoneticisi.java` and `AnketCevapYoneticisi.java` handle domain workflows, response aggregation, and multi-format report generation.
- **Data Access Layer (DAO):** `AnketDAO`, `SoruDAO`, `CevapDAO`, `KategoriDAO`, and `KullaniciDAO` isolate all JDBC/SQL queries from domain models.
- **Singleton Connection Manager & Simulation Fallback:** `VeritabaniBaglantiYoneticisi.java` centralizes JDBC connection handling via environment variables and gracefully falls back to an offline simulation mode with built-in sample data if SQL Server or the JDBC driver is unavailable.

### 🚀 Key Features

- **Clean OOP Hierarchy:** Shared entity metadata (`id`, `olusturulmaTarihi`) is inherited from the abstract `TemelVarlik` base class, while `Raporlanabilir` defines a polymorphic reporting contract (`TXT`, `CSV`, `HTML`).
- **Custom Domain Exceptions:** Dedicated exception types (`AnketBulunamadiException`, `GecersizIslemException`) for domain error handling.
- **Parameterized Queries:** All SQL CRUD operations use JDBC `PreparedStatement` to guard against SQL injection.
- **Complete T-SQL Schema:** Ready-to-run `sql/schema.sql` script including primary/foreign keys, check constraints, cascading deletes, and seed data.

### ⚙️ Setup & Execution

1. **Initialize SQL Server (Optional):** Run `sql/schema.sql` on your SQL Server instance to create the `AnketSistemi` database, tables, and sample records. Without a database connection, the application automatically runs in offline simulation mode.
2. **Configure Environment Variables:**
   - `ANKET_DB_URL` (default: `jdbc:sqlserver://localhost:1433;databaseName=AnketSistemi;encrypt=true;trustServerCertificate=true`)
   - `ANKET_DB_USER` (default: `anket_user`)
   - `ANKET_DB_PASS` (default: `""`)
3. **Compile & Run:**
   ```bash
   javac -encoding UTF-8 -d out $(find src -name "*.java")
   java -cp "out:mssql-jdbc.jar" anketsistemi.AnaUygulama
   ```

---

## 📄 License / Lisans

Distributed under the [MIT License](LICENSE).
