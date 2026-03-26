package anketsistemi.veritabani;

import anketsistemi.varlik.Cevap;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CevapDAO {
    private VeritabaniBaglantiYoneticisi baglantiYoneticisi;
    
    public CevapDAO() {
        baglantiYoneticisi = VeritabaniBaglantiYoneticisi.getOrnek();
    }
    
    public boolean ekle(Cevap cevap) {
        String sql = "INSERT INTO Cevaplar (anket_id, soru_id, kullanici_id, metin) VALUES (?, ?, ?, ?)";
        
        try (Connection baglanti = baglantiYoneticisi.baglantiAl();
             PreparedStatement komut = baglanti.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            komut.setInt(1, cevap.getAnketId());
            komut.setInt(2, cevap.getSoruId());
            if (cevap.getKullaniciId() != null) {
                komut.setInt(3, cevap.getKullaniciId());
            } else {
                komut.setNull(3, Types.INTEGER);
            }
            komut.setString(4, cevap.getMetin());
            
            int etkilenenSatir = komut.executeUpdate();
            
            if (etkilenenSatir > 0) {
                try (ResultSet sonuc = komut.getGeneratedKeys()) {
                    if (sonuc.next()) {
                        cevap.setId(sonuc.getInt(1));
                    }
                }
                return true;
            }
        } catch (SQLException e) {
            System.out.println("Hata: " + e.getMessage());
        }
        
        return false;
    }
    
    public Cevap idIleGetir(int id) {
        String sql = "SELECT * FROM Cevaplar WHERE id = ?";
        Cevap cevap = null;
        
        try (Connection baglanti = baglantiYoneticisi.baglantiAl();
             PreparedStatement komut = baglanti.prepareStatement(sql)) {
            
            komut.setInt(1, id);
            ResultSet sonuc = komut.executeQuery();
            
            if (sonuc.next()) {
                cevap = new Cevap(
                    sonuc.getInt("id"),
                    sonuc.getInt("anket_id"),
                    sonuc.getInt("soru_id"),
                    sonuc.getInt("kullanici_id"),
                    sonuc.getString("metin")
                );
                cevap.setOlusturulmaTarihi(sonuc.getTimestamp("olusturulma_tarihi"));
            }
        } catch (SQLException e) {
            System.out.println("Hata: " + e.getMessage());
        }
        
        return cevap;
    }
    
    public List<Cevap> anketIdIleGetir(int anketId) {
        List<Cevap> cevaplar = new ArrayList<>();
        String sql = "SELECT * FROM Cevaplar WHERE anket_id = ? ORDER BY olusturulma_tarihi";
        
        try (Connection baglanti = baglantiYoneticisi.baglantiAl();
             PreparedStatement komut = baglanti.prepareStatement(sql)) {
            
            komut.setInt(1, anketId);
            ResultSet sonuc = komut.executeQuery();
            
            while (sonuc.next()) {
                Cevap cevap = new Cevap(
                    sonuc.getInt("id"),
                    sonuc.getInt("anket_id"),
                    sonuc.getInt("soru_id"),
                    sonuc.getInt("kullanici_id"),
                    sonuc.getString("metin")
                );
                cevap.setOlusturulmaTarihi(sonuc.getTimestamp("olusturulma_tarihi"));
                cevaplar.add(cevap);
            }
        } catch (SQLException e) {
            System.out.println("Hata: " + e.getMessage());
        }
        
        return cevaplar;
    }
    
    public List<Cevap> soruIdIleGetir(int soruId) {
        List<Cevap> cevaplar = new ArrayList<>();
        String sql = "SELECT * FROM Cevaplar WHERE soru_id = ? ORDER BY olusturulma_tarihi";
        
        try (Connection baglanti = baglantiYoneticisi.baglantiAl();
             PreparedStatement komut = baglanti.prepareStatement(sql)) {
            
            komut.setInt(1, soruId);
            ResultSet sonuc = komut.executeQuery();
            
            while (sonuc.next()) {
                Cevap cevap = new Cevap(
                    sonuc.getInt("id"),
                    sonuc.getInt("anket_id"),
                    sonuc.getInt("soru_id"),
                    sonuc.getInt("kullanici_id"),
                    sonuc.getString("metin")
                );
                cevap.setOlusturulmaTarihi(sonuc.getTimestamp("olusturulma_tarihi"));
                cevaplar.add(cevap);
            }
        } catch (SQLException e) {
            System.out.println("Hata: " + e.getMessage());
        }
        
        return cevaplar;
    }
    
    public List<Cevap> kullaniciIdIleGetir(int kullaniciId) {
        List<Cevap> cevaplar = new ArrayList<>();
        String sql = "SELECT * FROM Cevaplar WHERE kullanici_id = ? ORDER BY olusturulma_tarihi";
        
        try (Connection baglanti = baglantiYoneticisi.baglantiAl();
             PreparedStatement komut = baglanti.prepareStatement(sql)) {
            
            komut.setInt(1, kullaniciId);
            ResultSet sonuc = komut.executeQuery();
            
            while (sonuc.next()) {
                Cevap cevap = new Cevap(
                    sonuc.getInt("id"),
                    sonuc.getInt("anket_id"),
                    sonuc.getInt("soru_id"),
                    sonuc.getInt("kullanici_id"),
                    sonuc.getString("metin")
                );
                cevap.setOlusturulmaTarihi(sonuc.getTimestamp("olusturulma_tarihi"));
                cevaplar.add(cevap);
            }
        } catch (SQLException e) {
            System.out.println("Hata: " + e.getMessage());
        }
        
        return cevaplar;
    }
    
    public boolean guncelle(Cevap cevap) {
        String sql = "UPDATE Cevaplar SET metin = ? WHERE id = ?";
        
        try (Connection baglanti = baglantiYoneticisi.baglantiAl();
             PreparedStatement komut = baglanti.prepareStatement(sql)) {
            
            komut.setString(1, cevap.getMetin());
            komut.setInt(2, cevap.getId());
            
            return komut.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Hata: " + e.getMessage());
        }
        
        return false;
    }
    
    public boolean sil(int id) {
        String sql = "DELETE FROM Cevaplar WHERE id = ?";
        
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
        String sql = "DELETE FROM Cevaplar WHERE anket_id = ?";
        
        try (Connection baglanti = baglantiYoneticisi.baglantiAl();
             PreparedStatement komut = baglanti.prepareStatement(sql)) {
            
            komut.setInt(1, anketId);
            return komut.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Hata: " + e.getMessage());
        }
        
        return false;
    }
    
    public boolean soruIdIleSil(int soruId) {
        String sql = "DELETE FROM Cevaplar WHERE soru_id = ?";
        
        try (Connection baglanti = baglantiYoneticisi.baglantiAl();
             PreparedStatement komut = baglanti.prepareStatement(sql)) {
            
            komut.setInt(1, soruId);
            return komut.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Hata: " + e.getMessage());
        }
        
        return false;
    }
}