package anketsistemi.varlik;

public class Anket extends TemelVarlik {
    private String baslik;
    private String aciklama;
    private int kullaniciId;
    private int kategoriId;
    private Kullanici olusturan;
    private Kategori kategori;
    
    public Anket() {
        super();
    }
    
    public Anket(int id, String baslik, String aciklama, int kullaniciId, int kategoriId) {
        super(id);
        this.baslik = baslik;
        this.aciklama = aciklama;
        this.kullaniciId = kullaniciId;
        this.kategoriId = kategoriId;
    }
    
    public String getBaslik() {
        return baslik;
    }
    
    public void setBaslik(String baslik) {
        this.baslik = baslik;
    }
    
    public String getAciklama() {
        return aciklama;
    }
    
    public void setAciklama(String aciklama) {
        this.aciklama = aciklama;
    }
    
    public int getKullaniciId() {
        return kullaniciId;
    }
    
    public void setKullaniciId(int kullaniciId) {
        this.kullaniciId = kullaniciId;
    }
    
    public int getKategoriId() {
        return kategoriId;
    }
    
    public void setKategoriId(int kategoriId) {
        this.kategoriId = kategoriId;
    }
    
    public Kullanici getOlusturan() {
        return olusturan;
    }
    
    public void setOlusturan(Kullanici olusturan) {
        this.olusturan = olusturan;
    }
    
    public Kategori getKategori() {
        return kategori;
    }
    
    public void setKategori(Kategori kategori) {
        this.kategori = kategori;
    }
    
    @Override
    public String toString() {
        return baslik + " - " + aciklama;
    }
}