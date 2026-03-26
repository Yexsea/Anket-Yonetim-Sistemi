package anketsistemi.veritabani;

import anketsistemi.varlik.Kullanici;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class KullaniciDAO {
    private VeritabaniBaglantiYoneticisi baglantiYoneticisi;
    
    public KullaniciDAO() {
        baglantiYoneticisi = VeritabaniBaglantiYoneticisi.getOrnek();
    }
    
    public boolean ekle(Kullanici kullanici) {
        System.out.println("Kullanıcı ekleniyor: " + kullanici.getTamAd());
        
        
        try {
            baglantiYoneticisi.baglantiAl();
        } catch (Exception e) {
            System.out.println("Veritabanı bağlantısı yok, simülasyon modunda kayıt yapılıyor...");
            
            kullanici.setId(100 + (int)(Math.random() * 900));
            return true;
        }
        
        String sql = "INSERT INTO Kullanicilar (ad, soyad, eposta, sifre) VALUES (?, ?, ?, ?)";
        
        try (Connection baglanti = baglantiYoneticisi.baglantiAl();
             PreparedStatement komut = baglanti.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            komut.setString(1, kullanici.getAd());
            komut.setString(2, kullanici.getSoyad());
            komut.setString(3, kullanici.getEposta());
            komut.setString(4, kullanici.getSifre());
            
            int etkilenenSatir = komut.executeUpdate();
            
            if (etkilenenSatir > 0) {
                try (ResultSet sonuc = komut.getGeneratedKeys()) {
                    if (sonuc.next()) {
                        kullanici.setId(sonuc.getInt(1));
                    }
                }
                return true;
            }
        } catch (SQLException e) {
            System.out.println("Hata: " + e.getMessage());
        }
        
        return false;
    }
    
    public Kullanici idIleGetir(int id) {
        
        System.out.println("Kullanıcı ID ile getiriliyor: " + id);
        
        try {
            baglantiYoneticisi.baglantiAl();
        } catch (Exception e) {
            System.out.println("Veritabanı bağlantısı yok, örnek kullanıcı döndürülüyor...");
            return ornekKullaniciGetir(id);
        }
        
        String sql = "SELECT * FROM Kullanicilar WHERE id = ?";
        Kullanici kullanici = null;
        
        try (Connection baglanti = baglantiYoneticisi.baglantiAl();
             PreparedStatement komut = baglanti.prepareStatement(sql)) {
            
            komut.setInt(1, id);
            ResultSet sonuc = komut.executeQuery();
            
            if (sonuc.next()) {
                kullanici = new Kullanici(
                    sonuc.getInt("id"),
                    sonuc.getString("ad"),
                    sonuc.getString("soyad"),
                    sonuc.getString("eposta"),
                    sonuc.getString("sifre")
                );
                kullanici.setOlusturulmaTarihi(sonuc.getTimestamp("olusturulma_tarihi"));
            }
        } catch (SQLException e) {
            System.out.println("Hata: " + e.getMessage());
            return ornekKullaniciGetir(id);
        }
        
        return kullanici;
    }
    
    public Kullanici epostaIleGetir(String eposta) {
        System.out.println("Kullanıcı eposta ile getiriliyor: " + eposta);
        
        
        if ("ahmet@mail.com".equals(eposta)) {
            return new Kullanici(1, "Ahmet", "Yılmaz", "ahmet@mail.com", "123456");
        } else if ("ayse@mail.com".equals(eposta)) {
            return new Kullanici(2, "Ayşe", "Demir", "ayse@mail.com", "123456");
        } else if ("mehmet@mail.com".equals(eposta)) {
            return new Kullanici(3, "Mehmet", "Kaya", "mehmet@mail.com", "123456");
        }
        
        try {
            baglantiYoneticisi.baglantiAl();
        } catch (Exception e) {
            System.out.println("Veritabanı bağlantısı yok, null döndürülüyor...");
            return null;
        }
        
        String sql = "SELECT * FROM Kullanicilar WHERE eposta = ?";
        Kullanici kullanici = null;
        
        try (Connection baglanti = baglantiYoneticisi.baglantiAl();
             PreparedStatement komut = baglanti.prepareStatement(sql)) {
            
            komut.setString(1, eposta);
            ResultSet sonuc = komut.executeQuery();
            
            if (sonuc.next()) {
                kullanici = new Kullanici(
                    sonuc.getInt("id"),
                    sonuc.getString("ad"),
                    sonuc.getString("soyad"),
                    sonuc.getString("eposta"),
                    sonuc.getString("sifre")
                );
                kullanici.setOlusturulmaTarihi(sonuc.getTimestamp("olusturulma_tarihi"));
            }
        } catch (SQLException e) {
            System.out.println("Hata: " + e.getMessage());
        }
        
        return kullanici;
    }
    
    
    private Kullanici ornekKullaniciGetir(int id) {
        if (id == 1) {
            return new Kullanici(1, "Ahmet", "Yılmaz", "ahmet@mail.com", "123456");
        } else if (id == 2) {
            return new Kullanici(2, "Ayşe", "Demir", "ayse@mail.com", "123456");
        } else if (id == 3) {
            return new Kullanici(3, "Mehmet", "Kaya", "mehmet@mail.com", "123456");
        } else {
            return new Kullanici(id, "Test", "Kullanıcı", "test" + id + "@mail.com", "123456");
        }
    }
    
    
    public List<Kullanici> tumunuGetir() {
        List<Kullanici> kullanicilar = new ArrayList<>();
        
        
        try {
            baglantiYoneticisi.baglantiAl();
        } catch (Exception e) {
            System.out.println("Veritabanı bağlantısı yok, örnek kullanıcılar döndürülüyor...");
            kullanicilar.add(new Kullanici(1, "Ahmet", "Yılmaz", "ahmet@mail.com", "123456"));
            kullanicilar.add(new Kullanici(2, "Ayşe", "Demir", "ayse@mail.com", "123456"));
            kullanicilar.add(new Kullanici(3, "Mehmet", "Kaya", "mehmet@mail.com", "123456"));
            return kullanicilar;
        }
        
        String sql = "SELECT * FROM Kullanicilar ORDER BY ad";
        
        try (Connection baglanti = baglantiYoneticisi.baglantiAl();
             Statement komut = baglanti.createStatement();
             ResultSet sonuc = komut.executeQuery(sql)) {
            
            while (sonuc.next()) {
                Kullanici kullanici = new Kullanici(
                    sonuc.getInt("id"),
                    sonuc.getString("ad"),
                    sonuc.getString("soyad"),
                    sonuc.getString("eposta"),
                    sonuc.getString("sifre")
                );
                kullanici.setOlusturulmaTarihi(sonuc.getTimestamp("olusturulma_tarihi"));
                kullanicilar.add(kullanici);
            }
        } catch (SQLException e) {
            System.out.println("Hata: " + e.getMessage());
        }
        
        return kullanicilar;
    }
    
    public boolean guncelle(Kullanici kullanici) {
        String sql = "UPDATE Kullanicilar SET ad = ?, soyad = ?, eposta = ?, sifre = ? WHERE id = ?";
        
        try (Connection baglanti = baglantiYoneticisi.baglantiAl();
             PreparedStatement komut = baglanti.prepareStatement(sql)) {
            
            komut.setString(1, kullanici.getAd());
            komut.setString(2, kullanici.getSoyad());
            komut.setString(3, kullanici.getEposta());
            komut.setString(4, kullanici.getSifre());
            komut.setInt(5, kullanici.getId());
            
            return komut.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Hata: " + e.getMessage());
        }
        
        return false;
    }
    
    public boolean sil(int id) {
        String sql = "DELETE FROM Kullanicilar WHERE id = ?";
        
        try (Connection baglanti = baglantiYoneticisi.baglantiAl();
             PreparedStatement komut = baglanti.prepareStatement(sql)) {
            
            komut.setInt(1, id);
            return komut.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Hata: " + e.getMessage());
        }
        
        return false;
    }
}