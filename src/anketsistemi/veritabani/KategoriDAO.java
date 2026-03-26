package anketsistemi.veritabani;

import anketsistemi.varlik.Kategori;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class KategoriDAO {
    private VeritabaniBaglantiYoneticisi baglantiYoneticisi;
    
    public KategoriDAO() {
        baglantiYoneticisi = VeritabaniBaglantiYoneticisi.getOrnek();
    }
    
    public boolean ekle(Kategori kategori) {
        String sql = "INSERT INTO Kategoriler (ad, aciklama) VALUES (?, ?)";
        
        try (Connection baglanti = baglantiYoneticisi.baglantiAl();
             PreparedStatement komut = baglanti.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            komut.setString(1, kategori.getAd());
            komut.setString(2, kategori.getAciklama());
            
            int etkilenenSatir = komut.executeUpdate();
            
            if (etkilenenSatir > 0) {
                try (ResultSet sonuc = komut.getGeneratedKeys()) {
                    if (sonuc.next()) {
                        kategori.setId(sonuc.getInt(1));
                    }
                }
                return true;
            }
        } catch (SQLException e) {
            System.out.println("Hata: " + e.getMessage());
        }
        
        return false;
    }
    
    public Kategori idIleGetir(int id) {
        String sql = "SELECT * FROM Kategoriler WHERE id = ?";
        Kategori kategori = null;
        
        try (Connection baglanti = baglantiYoneticisi.baglantiAl();
             PreparedStatement komut = baglanti.prepareStatement(sql)) {
            
            komut.setInt(1, id);
            ResultSet sonuc = komut.executeQuery();
            
            if (sonuc.next()) {
                kategori = new Kategori(
                    sonuc.getInt("id"),
                    sonuc.getString("ad"),
                    sonuc.getString("aciklama")
                );
                kategori.setOlusturulmaTarihi(sonuc.getTimestamp("olusturulma_tarihi"));
            }
        } catch (SQLException e) {
            System.out.println("Hata: " + e.getMessage());
        }
        
        return kategori;
    }
    
    public List<Kategori> tumunuGetir() {
        List<Kategori> kategoriler = new ArrayList<>();
        String sql = "SELECT * FROM Kategoriler ORDER BY ad";
        
        try (Connection baglanti = baglantiYoneticisi.baglantiAl();
             Statement komut = baglanti.createStatement();
             ResultSet sonuc = komut.executeQuery(sql)) {
            
            while (sonuc.next()) {
                Kategori kategori = new Kategori(
                    sonuc.getInt("id"),
                    sonuc.getString("ad"),
                    sonuc.getString("aciklama")
                );
                kategori.setOlusturulmaTarihi(sonuc.getTimestamp("olusturulma_tarihi"));
                kategoriler.add(kategori);
            }
        } catch (SQLException e) {
            System.out.println("Hata: " + e.getMessage());
        }
        
        return kategoriler;
    }
    
    public boolean guncelle(Kategori kategori) {
        String sql = "UPDATE Kategoriler SET ad = ?, aciklama = ? WHERE id = ?";
        
        try (Connection baglanti = baglantiYoneticisi.baglantiAl();
             PreparedStatement komut = baglanti.prepareStatement(sql)) {
            
            komut.setString(1, kategori.getAd());
            komut.setString(2, kategori.getAciklama());
            komut.setInt(3, kategori.getId());
            
            return komut.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Hata: " + e.getMessage());
        }
        
        return false;
    }
    
    public boolean sil(int id) {
        String sql = "DELETE FROM Kategoriler WHERE id = ?";
        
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