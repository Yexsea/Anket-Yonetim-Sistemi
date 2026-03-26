package anketsistemi.varlik;

public class Kategori extends TemelVarlik {
    private String ad;
    private String aciklama;
    
    public Kategori() {
        super();
    }
    
    public Kategori(int id, String ad, String aciklama) {
        super(id);
        this.ad = ad;
        this.aciklama = aciklama;
    }
    
    public String getAd() {
        return ad;
    }
    
    public void setAd(String ad) {
        this.ad = ad;
    }
    
    public String getAciklama() {
        return aciklama;
    }
    
    public void setAciklama(String aciklama) {
        this.aciklama = aciklama;
    }
    
    @Override
    public String toString() {
        return ad;
    }
}