package anketsistemi.veritabani;

import anketsistemi.varlik.Soru;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SoruDAO {
    private VeritabaniBaglantiYoneticisi baglantiYoneticisi;
    
    public SoruDAO() {
        baglantiYoneticisi = VeritabaniBaglantiYoneticisi.getOrnek();
    }
    
    public boolean ekle(Soru soru) {
        System.out.println("Soru ekleniyor: " + soru.getMetin());
        
        // Veritabanı bağlantısı yoksa simülasyon
        try {
            baglantiYoneticisi.baglantiAl();
        } catch (Exception e) {
            System.out.println("Veritabanı bağlantısı yok, simülasyon modunda çalışıyor...");
            return true;
        }
        
        String sql = "INSERT INTO Sorular (anket_id, metin, tip, zorunlu_mu, sira_no) VALUES (?, ?, ?, ?, ?)";
        
        try (Connection baglanti = baglantiYoneticisi.baglantiAl();
             PreparedStatement komut = baglanti.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            komut.setInt(1, soru.getAnketId());
            komut.setString(2, soru.getMetin());
            komut.setString(3, soru.getTip());
            komut.setBoolean(4, soru.isZorunluMu());
            komut.setInt(5, soru.getSiraNo());
            
            int etkilenenSatir = komut.executeUpdate();
            
            if (etkilenenSatir > 0) {
                try (ResultSet sonuc = komut.getGeneratedKeys()) {
                    if (sonuc.next()) {
                        soru.setId(sonuc.getInt(1));
                    }
                }
                return true;
            }
        } catch (SQLException e) {
            System.out.println("Hata: " + e.getMessage());
        }
        
        return false;
    }
    
    public Soru idIleGetir(int id) {
        String sql = "SELECT * FROM Sorular WHERE id = ?";
        Soru soru = null;
        
        try (Connection baglanti = baglantiYoneticisi.baglantiAl();
             PreparedStatement komut = baglanti.prepareStatement(sql)) {
            
            komut.setInt(1, id);
            ResultSet sonuc = komut.executeQuery();
            
            if (sonuc.next()) {
                soru = new Soru(
                    sonuc.getInt("id"),
                    sonuc.getInt("anket_id"),
                    sonuc.getString("metin"),
                    sonuc.getString("tip"),
                    sonuc.getBoolean("zorunlu_mu"),
                    sonuc.getInt("sira_no")
                );
                soru.setOlusturulmaTarihi(sonuc.getTimestamp("olusturulma_tarihi"));
            }
        } catch (SQLException e) {
            System.out.println("Hata: " + e.getMessage());
        }
        
        return soru;
    }
    
    public List<Soru> anketIdIleGetir(int anketId) {
        System.out.println("Anket " + anketId + " için sorular getiriliyor (simülasyon)...");
        
        
        try {
            baglantiYoneticisi.baglantiAl();
        } catch (Exception e) {
            System.out.println("Veritabanı bağlantısı yok, örnek sorular döndürülüyor...");
            return ornekSorularGetir(anketId);
        }
        
        List<Soru> sorular = new ArrayList<>();
        String sql = "SELECT * FROM Sorular WHERE anket_id = ? ORDER BY sira_no";
        
        try (Connection baglanti = baglantiYoneticisi.baglantiAl();
             PreparedStatement komut = baglanti.prepareStatement(sql)) {
            
            komut.setInt(1, anketId);
            ResultSet sonuc = komut.executeQuery();
            
            while (sonuc.next()) {
                Soru soru = new Soru(
                    sonuc.getInt("id"),
                    sonuc.getInt("anket_id"),
                    sonuc.getString("metin"),
                    sonuc.getString("tip"),
                    sonuc.getBoolean("zorunlu_mu"),
                    sonuc.getInt("sira_no")
                );
                soru.setOlusturulmaTarihi(sonuc.getTimestamp("olusturulma_tarihi"));
                sorular.add(soru);
            }
        } catch (SQLException e) {
            System.out.println("Hata: " + e.getMessage());
            return ornekSorularGetir(anketId);
        }
        
        return sorular;
    }
    
    
    private List<Soru> ornekSorularGetir(int anketId) {
        List<Soru> sorular = new ArrayList<>();
        
        if (anketId == 1) {
            sorular.add(new Soru(1, anketId, "Okulun eğitim kalitesinden memnun musunuz?", "evet_hayir", true, 1));
            sorular.add(new Soru(2, anketId, "Hangi dersleri daha çok seviyorsunuz?", "metin", false, 2));
            sorular.add(new Soru(3, anketId, "Öğretmenlerinizle iletişiminiz nasıl?", "coktan_secmeli", true, 3));
        } else if (anketId == 2) {
            sorular.add(new Soru(4, anketId, "Günde kaç saat telefon kullanıyorsunuz?", "coktan_secmeli", true, 1));
            sorular.add(new Soru(5, anketId, "Hangi sosyal medya platformlarını kullanıyorsunuz?", "metin", false, 2));
        } else {
            sorular.add(new Soru(6, anketId, "Online dersleri verimli buluyor musunuz?", "evet_hayir", true, 1));
            sorular.add(new Soru(7, anketId, "En çok hangi platform üzerinden ders alıyorsunuz?", "coktan_secmeli", true, 2));
        }
        
        return sorular;
    }
    
    public boolean guncelle(Soru soru) {
        String sql = "UPDATE Sorular SET metin = ?, tip = ?, zorunlu_mu = ?, sira_no = ? WHERE id = ?";
        
        try (Connection baglanti = baglantiYoneticisi.baglantiAl();
             PreparedStatement komut = baglanti.prepareStatement(sql)) {
            
            komut.setString(1, soru.getMetin());
            komut.setString(2, soru.getTip());
            komut.setBoolean(3, soru.isZorunluMu());
            komut.setInt(4, soru.getSiraNo());
            komut.setInt(5, soru.getId());
            
            return komut.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Hata: " + e.getMessage());
        }
        
        return false;
    }
    
    public boolean sil(int id) {
        String sql = "DELETE FROM Sorular WHERE id = ?";
        
        try (Connection baglanti = baglantiYoneticisi.baglantiAl();
             PreparedStatement komut = baglanti.prepareStatement(sql)) {
            
            komut.setInt(1, id);
            return komut.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Hata: " + e.getMessage());
        }
        
        return false;
    }
    
    public boolean anketIdIleSil(int anketId) {
        String sql = "DELETE FROM Sorular WHERE anket_id = ?";
        
        try (Connection baglanti = baglantiYoneticisi.baglantiAl();
             PreparedStatement komut = baglanti.prepareStatement(sql)) {
            
            komut.setInt(1, anketId);
            return komut.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Hata: " + e.getMessage());
        }
        
        return false;
    }
}