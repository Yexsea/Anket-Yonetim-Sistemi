package anketsistemi.varlik;

public class Kullanici extends TemelVarlik {
    private String ad;
    private String soyad;
    private String eposta;
    private String sifre;
    
    public Kullanici() {
        super();
    }
    
    public Kullanici(int id, String ad, String soyad, String eposta, String sifre) {
        super(id);
        this.ad = ad;
        this.soyad = soyad;
        this.eposta = eposta;
        this.sifre = sifre;
    }
    
    public String getAd() {
        return ad;
    }
    
    public void setAd(String ad) {
        this.ad = ad;
    }
    
    public String getSoyad() {
        return soyad;
    }
    
    public void setSoyad(String soyad) {
        this.soyad = soyad;
    }
    
    public String getEposta() {
        return eposta;
    }
    
    public void setEposta(String eposta) {
        this.eposta = eposta;
    }
    
    public String getSifre() {
        return sifre;
    }
    
    public void setSifre(String sifre) {
        this.sifre = sifre;
    }
    
    public String getTamAd() {
        return ad + " " + soyad;
    }
    
    @Override
    public String toString() {
        return getTamAd() + " (" + eposta + ")";
    }
}