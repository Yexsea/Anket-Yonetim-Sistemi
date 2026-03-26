package anketsistemi.varlik;

import java.util.Date;

public abstract class TemelVarlik {
    private int id;
    private Date olusturulmaTarihi;
    
    public TemelVarlik() {
        this.olusturulmaTarihi = new Date();
    }
    
    public TemelVarlik(int id) {
        this.id = id;
        this.olusturulmaTarihi = new Date();
    }
    
    public int getId() {
        return id;
    }
    
    public void setId(int id) {
        this.id = id;
    }
    
    public Date getOlusturulmaTarihi() {
        return olusturulmaTarihi;
    }
    
    public void setOlusturulmaTarihi(Date olusturulmaTarihi) {
        this.olusturulmaTarihi = olusturulmaTarihi;
    }
}