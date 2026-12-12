-- ============================================================
-- Kurumsal Anket Yönetim Sistemi - Microsoft SQL Server Şeması
-- ============================================================

IF DB_ID(N'AnketSistemi') IS NULL
BEGIN
    CREATE DATABASE AnketSistemi;
END
GO

USE AnketSistemi;
GO

IF OBJECT_ID(N'dbo.Cevaplar', N'U') IS NOT NULL DROP TABLE dbo.Cevaplar;
IF OBJECT_ID(N'dbo.Sorular', N'U') IS NOT NULL DROP TABLE dbo.Sorular;
IF OBJECT_ID(N'dbo.Anketler', N'U') IS NOT NULL DROP TABLE dbo.Anketler;
IF OBJECT_ID(N'dbo.Kategoriler', N'U') IS NOT NULL DROP TABLE dbo.Kategoriler;
IF OBJECT_ID(N'dbo.Kullanicilar', N'U') IS NOT NULL DROP TABLE dbo.Kullanicilar;
GO

CREATE TABLE dbo.Kullanicilar (
    id INT IDENTITY(1,1) PRIMARY KEY,
    ad NVARCHAR(100) NOT NULL,
    soyad NVARCHAR(100) NOT NULL,
    eposta NVARCHAR(255) NOT NULL UNIQUE,
    sifre NVARCHAR(255) NOT NULL,
    olusturulma_tarihi DATETIME2 NOT NULL DEFAULT SYSDATETIME()
);
GO

CREATE TABLE dbo.Kategoriler (
    id INT IDENTITY(1,1) PRIMARY KEY,
    ad NVARCHAR(100) NOT NULL,
    aciklama NVARCHAR(500) NULL,
    olusturulma_tarihi DATETIME2 NOT NULL DEFAULT SYSDATETIME()
);
GO

CREATE TABLE dbo.Anketler (
    id INT IDENTITY(1,1) PRIMARY KEY,
    baslik NVARCHAR(255) NOT NULL,
    aciklama NVARCHAR(MAX) NULL,
    kullanici_id INT NOT NULL,
    kategori_id INT NOT NULL,
    olusturulma_tarihi DATETIME2 NOT NULL DEFAULT SYSDATETIME(),
    CONSTRAINT FK_Anketler_Kullanicilar FOREIGN KEY (kullanici_id) REFERENCES dbo.Kullanicilar(id),
    CONSTRAINT FK_Anketler_Kategoriler FOREIGN KEY (kategori_id) REFERENCES dbo.Kategoriler(id)
);
GO

CREATE TABLE dbo.Sorular (
    id INT IDENTITY(1,1) PRIMARY KEY,
    anket_id INT NOT NULL,
    metin NVARCHAR(MAX) NOT NULL,
    tip NVARCHAR(50) NOT NULL CHECK (tip IN (N'metin', N'coktan_secmeli', N'evet_hayir')),
    zorunlu_mu BIT NOT NULL DEFAULT 1,
    sira_no INT NOT NULL,
    olusturulma_tarihi DATETIME2 NOT NULL DEFAULT SYSDATETIME(),
    CONSTRAINT FK_Sorular_Anketler FOREIGN KEY (anket_id) REFERENCES dbo.Anketler(id) ON DELETE CASCADE
);
GO

CREATE TABLE dbo.Cevaplar (
    id INT IDENTITY(1,1) PRIMARY KEY,
    anket_id INT NOT NULL,
    soru_id INT NOT NULL,
    kullanici_id INT NULL,
    metin NVARCHAR(MAX) NOT NULL,
    olusturulma_tarihi DATETIME2 NOT NULL DEFAULT SYSDATETIME(),
    CONSTRAINT FK_Cevaplar_Anketler FOREIGN KEY (anket_id) REFERENCES dbo.Anketler(id),
    CONSTRAINT FK_Cevaplar_Sorular FOREIGN KEY (soru_id) REFERENCES dbo.Sorular(id) ON DELETE CASCADE,
    CONSTRAINT FK_Cevaplar_Kullanicilar FOREIGN KEY (kullanici_id) REFERENCES dbo.Kullanicilar(id)
);
GO

-- ============================================================
-- Örnek Başlangıç Verileri (Seed Data)
-- ============================================================

INSERT INTO dbo.Kullanicilar (ad, soyad, eposta, sifre) VALUES
(N'Ahmet', N'Yılmaz', N'ahmet@mail.com', N'demo_pass_1'),
(N'Ayşe', N'Demir', N'ayse@mail.com', N'demo_pass_2'),
(N'Mehmet', N'Kaya', N'mehmet@mail.com', N'demo_pass_3');

INSERT INTO dbo.Kategoriler (ad, aciklama) VALUES
(N'Eğitim', N'Eğitim ve öğretim değerlendirme anketleri'),
(N'Teknoloji', N'Günlük teknoloji ve yazılım kullanım anketleri'),
(N'Kurumsal', N'Kurum içi memnuniyet ve geri bildirim anketleri');

INSERT INTO dbo.Anketler (baslik, aciklama, kullanici_id, kategori_id) VALUES
(N'Eğitim Memnuniyeti', N'Dönem sonu eğitim kalitesi memnuniyet anketi', 1, 1),
(N'Teknoloji Kullanımı', N'Günlük dijital araç ve teknoloji kullanım alışkanlıkları', 1, 2),
(N'Online Eğitim Tercihleri', N'Uzaktan eğitim platformları ve verimlilik değerlendirmesi', 2, 1);

INSERT INTO dbo.Sorular (anket_id, metin, tip, zorunlu_mu, sira_no) VALUES
(1, N'Okulun eğitim kalitesinden memnun musunuz?', N'evet_hayir', 1, 1),
(1, N'Hangi dersleri daha çok seviyorsunuz?', N'metin', 0, 2),
(1, N'Öğretmenlerinizle iletişiminiz nasıl?', N'coktan_secmeli', 1, 3),
(2, N'Günde kaç saat telefon kullanıyorsunuz?', N'coktan_secmeli', 1, 1),
(2, N'Hangi sosyal medya platformlarını kullanıyorsunuz?', N'metin', 0, 2),
(3, N'Online dersleri verimli buluyor musunuz?', N'evet_hayir', 1, 1),
(3, N'En çok hangi platform üzerinden ders alıyorsunuz?', N'coktan_secmeli', 1, 2);

INSERT INTO dbo.Cevaplar (anket_id, soru_id, kullanici_id, metin) VALUES
(1, 1, 2, N'Evet'),
(1, 2, 2, N'Nesne Yönelimli Programlama ve Veritabanı Sistemleri'),
(1, 3, 2, N'A'),
(1, 1, 3, N'Evet'),
(2, 4, 3, N'B'),
(3, 6, NULL, N'Hayır');
GO
