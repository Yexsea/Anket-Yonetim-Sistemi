package anketsistemi.varlik;

public class Soru extends TemelVarlik {
    private int anketId;
    private String metin;
    private String tip;
    private boolean zorunluMu;
    private int siraNo;
    
    public Soru() {
        super();
    }
    
    public Soru(int id, int anketId, String metin, String tip, boolean zorunluMu, int siraNo) {
        super(id);
        this.anketId = anketId;
        this.metin = metin;
        this.tip = tip;
        this.zorunluMu = zorunluMu;
        this.siraNo = siraNo;
    }
    
    public int getAnketId() {
        return anketId;
    }
    
    public void setAnketId(int anketId) {
        this.anketId = anketId;
    }
    
    public String getMetin() {
        return metin;
    }
    
    public void setMetin(String metin) {
        this.metin = metin;
    }
    
    public String getTip() {
        return tip;
    }
    
    public void setTip(String tip) {
        this.tip = tip;
    }
    
    public boolean isZorunluMu() {
        return zorunluMu;
    }
    
    public void setZorunluMu(boolean zorunluMu) {
        this.zorunluMu = zorunluMu;
    }
    
    public int getSiraNo() {
        return siraNo;
    }
    
    public void setSiraNo(int siraNo) {
        this.siraNo = siraNo;
    }
    
    @Override
    public String toString() {
        return siraNo + ". " + metin + " (" + tip + ")";
    }
}