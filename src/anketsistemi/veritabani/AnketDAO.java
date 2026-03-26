package anketsistemi.veritabani;

import anketsistemi.varlik.Anket;
import anketsistemi.varlik.Kullanici;
import anketsistemi.varlik.Kategori;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AnketDAO {
    private VeritabaniBaglantiYoneticisi baglantiYoneticisi;
    private KullaniciDAO kullaniciDAO;
    private KategoriDAO kategoriDAO;
    
    public AnketDAO() {
        baglantiYoneticisi = VeritabaniBaglantiYoneticisi.getOrnek();
        kullaniciDAO = new KullaniciDAO();
        kategoriDAO = new KategoriDAO();
    }
    
    public boolean ekle(Anket anket) {
        System.out.println("Anket ekleniyor: " + anket.getBaslik());
        
      
        try {
            baglantiYoneticisi.baglantiAl();
        } catch (Exception e) {
            System.out.println("Veritabanı bağlantısı yok, simülasyon modunda çalışıyor...");
            return true;
        }
        
        String sql = "INSERT INTO Anketler (baslik, aciklama, kullanici_id, kategori_id) VALUES (?, ?, ?, ?)";
        
        try (Connection baglanti = baglantiYoneticisi.baglantiAl();
             PreparedStatement komut = baglanti.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            komut.setString(1, anket.getBaslik());
            komut.setString(2, anket.getAciklama());
            komut.setInt(3, anket.getKullaniciId());
            komut.setInt(4, anket.getKategoriId());
            
            int etkilenenSatir = komut.executeUpdate();
            
            if (etkilenenSatir > 0) {
                try (ResultSet sonuc = komut.getGeneratedKeys()) {
                    if (sonuc.next()) {
                        anket.setId(sonuc.getInt(1));
                    }
                }
                return true;
            }
        } catch (SQLException e) {
            System.out.println("Hata: " + e.getMessage());
        }
        
        return false;
    }
    
    public Anket idIleGetir(int id) {
        String sql = "SELECT * FROM Anketler WHERE id = ?";
        Anket anket = null;
        
        try (Connection baglanti = baglantiYoneticisi.baglantiAl();
             PreparedStatement komut = baglanti.prepareStatement(sql)) {
            
            komut.setInt(1, id);
            ResultSet sonuc = komut.executeQuery();
            
            if (sonuc.next()) {
                anket = new Anket(
                    sonuc.getInt("id"),
                    sonuc.getString("baslik"),
                    sonuc.getString("aciklama"),
                    sonuc.getInt("kullanici_id"),
                    sonuc.getInt("kategori_id")
                );
                anket.setOlusturulmaTarihi(sonuc.getTimestamp("olusturulma_tarihi")); // DÜZELTME: setOlusturulmaTarihi olacak
                
                Kullanici olusturan = kullaniciDAO.idIleGetir(anket.getKullaniciId());
                Kategori kategori = kategoriDAO.idIleGetir(anket.getKategoriId());
                anket.setOlusturan(olusturan);
                anket.setKategori(kategori);
            }
        } catch (SQLException e) {
            System.out.println("Hata: " + e.getMessage());
        }
        
        return anket;
    }
    
    public List<Anket> tumunuGetir() {
        System.out.println("Tüm anketler getiriliyor (simülasyon modu)...");
        
       
        try {
            baglantiYoneticisi.baglantiAl();
        } catch (Exception e) {
            System.out.println("Veritabanı bağlantısı yok, örnek veriler döndürülüyor...");
            return ornekAnketlerGetir();
        }
        
        List<Anket> anketler = new ArrayList<>();
        String sql = "SELECT * FROM Anketler ORDER BY olusturulma_tarihi DESC";
        
        try (Connection baglanti = baglantiYoneticisi.baglantiAl();
             Statement komut = baglanti.createStatement();
             ResultSet sonuc = komut.executeQuery(sql)) {
            
            while (sonuc.next()) {
                Anket anket = new Anket(
                    sonuc.getInt("id"),
                    sonuc.getString("baslik"),
                    sonuc.getString("aciklama"),
                    sonuc.getInt("kullanici_id"),
                    sonuc.getInt("kategori_id")
                );
                anket.setOlusturulmaTarihi(sonuc.getTimestamp("olusturulma_tarihi"));
                
                Kullanici olusturan = kullaniciDAO.idIleGetir(anket.getKullaniciId());
                Kategori kategori = kategoriDAO.idIleGetir(anket.getKategoriId());
                anket.setOlusturan(olusturan);
                anket.setKategori(kategori);
                
                anketler.add(anket);
            }
        } catch (SQLException e) {
            System.out.println("Hata: " + e.getMessage());
            return ornekAnketlerGetir();
        }
        
        return anketler;
    }
    
    
    private List<Anket> ornekAnketlerGetir() {
        List<Anket> anketler = new ArrayList<>();
        
       
        Kullanici ornekKullanici = new Kullanici(1, "Ahmet", "Yılmaz", "ahmet@mail.com", "123456");
        
        
        Kategori egitimKategori = new Kategori(1, "Eğitim", "Eğitim anketleri");
        Kategori teknolojiKategori = new Kategori(2, "Teknoloji", "Teknoloji anketleri");
        
        
        Anket anket1 = new Anket(1, "Eğitim Memnuniyeti", "Okul memnuniyet anketi", 1, 1);
        anket1.setOlusturan(ornekKullanici);
        anket1.setKategori(egitimKategori);
        anketler.add(anket1);
        
        Anket anket2 = new Anket(2, "Teknoloji Kullanımı", "Günlük teknoloji kullanım anketi", 1, 2);
        anket2.setOlusturan(ornekKullanici);
        anket2.setKategori(teknolojiKategori);
        anketler.add(anket2);
        
        Anket anket3 = new Anket(3, "Online Eğitim Tercihleri", "Uzaktan eğitim tercihleri anketi", 1, 1);
        anket3.setOlusturan(ornekKullanici);
        anket3.setKategori(egitimKategori);
        anketler.add(anket3);
        
        return anketler;
    }
    
    public List<Anket> kullaniciIdIleGetir(int kullaniciId) {
        List<Anket> anketler = new ArrayList<>();
        String sql = "SELECT * FROM Anketler WHERE kullanici_id = ? ORDER BY olusturulma_tarihi DESC";
        
        try (Connection baglanti = baglantiYoneticisi.baglantiAl();
             PreparedStatement komut = baglanti.prepareStatement(sql)) {
            
            komut.setInt(1, kullaniciId);
            ResultSet sonuc = komut.executeQuery();
            
            while (sonuc.next()) {
                Anket anket = new Anket(
                    sonuc.getInt("id"),
                    sonuc.getString("baslik"),
                    sonuc.getString("aciklama"),
                    sonuc.getInt("kullanici_id"),
                    sonuc.getInt("kategori_id")
                );
                anket.setOlusturulmaTarihi(sonuc.getTimestamp("olusturulma_tarihi"));
                
                Kullanici olusturan = kullaniciDAO.idIleGetir(anket.getKullaniciId());
                Kategori kategori = kategoriDAO.idIleGetir(anket.getKategoriId());
                anket.setOlusturan(olusturan);
                anket.setKategori(kategori);
                
                anketler.add(anket);
            }
        } catch (SQLException e) {
            System.out.println("Hata: " + e.getMessage());
        }
        
        return anketler;
    }
    
    public List<Anket> kategoriIdIleGetir(int kategoriId) {
        List<Anket> anketler = new ArrayList<>();
        String sql = "SELECT * FROM Anketler WHERE kategori_id = ? ORDER BY olusturulma_tarihi DESC";
        
        try (Connection baglanti = baglantiYoneticisi.baglantiAl();
             PreparedStatement komut = baglanti.prepareStatement(sql)) {
            
            komut.setInt(1, kategoriId);
            ResultSet sonuc = komut.executeQuery();
            
            while (sonuc.next()) {
                Anket anket = new Anket(
                    sonuc.getInt("id"),
                    sonuc.getString("baslik"),
                    sonuc.getString("aciklama"),
                    sonuc.getInt("kullanici_id"),
                    sonuc.getInt("kategori_id")
                );
                anket.setOlusturulmaTarihi(sonuc.getTimestamp("olusturulma_tarihi"));
                
                Kullanici olusturan = kullaniciDAO.idIleGetir(anket.getKullaniciId());
                Kategori kategori = kategoriDAO.idIleGetir(anket.getKategoriId());
                anket.setOlusturan(olusturan);
                anket.setKategori(kategori);
                
                anketler.add(anket);
            }
        } catch (SQLException e) {
            System.out.println("Hata: " + e.getMessage());
        }
        
        return anketler;
    }
    
    public boolean guncelle(Anket anket) {
        String sql = "UPDATE Anketler SET baslik = ?, aciklama = ?, kategori_id = ? WHERE id = ?";
        
        try (Connection baglanti = baglantiYoneticisi.baglantiAl();
             PreparedStatement komut = baglanti.prepareStatement(sql)) {
            
            komut.setString(1, anket.getBaslik());
            komut.setString(2, anket.getAciklama());
            komut.setInt(3, anket.getKategoriId());
            komut.setInt(4, anket.getId());
            
            return komut.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Hata: " + e.getMessage());
        }
        
        return false;
    }
    
    public boolean sil(int id) {
        String sql = "DELETE FROM Anketler WHERE id = ?";
        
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