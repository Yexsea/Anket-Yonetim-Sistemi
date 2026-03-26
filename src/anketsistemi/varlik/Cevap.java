package anketsistemi.varlik;

public class Cevap extends TemelVarlik {
    private int anketId;
    private int soruId;
    private Integer kullaniciId;
    private String metin;
    private Soru soru;
    
    public Cevap() {
        super();
    }
    
    public Cevap(int id, int anketId, int soruId, Integer kullaniciId, String metin) {
        super(id);
        this.anketId = anketId;
        this.soruId = soruId;
        this.kullaniciId = kullaniciId;
        this.metin = metin;
    }
    
    public int getAnketId() {
        return anketId;
    }
    
    public void setAnketId(int anketId) {
        this.anketId = anketId;
    }
    
    public int getSoruId() {
        return soruId;
    }
    
    public void setSoruId(int soruId) {
        this.soruId = soruId;
    }
    
    public Integer getKullaniciId() {
        return kullaniciId;
    }
    
    public void setKullaniciId(Integer kullaniciId) {
        this.kullaniciId = kullaniciId;
    }
    
    public String getMetin() {
        return metin;
    }
    
    public void setMetin(String metin) {
        this.metin = metin;
    }
    
    public Soru getSoru() {
        return soru;
    }
    
    public void setSoru(Soru soru) {
        this.soru = soru;
    }
    
    @Override
    public String toString() {
        return "Soru: " + soruId + ", Cevap: " + metin;
    }
}