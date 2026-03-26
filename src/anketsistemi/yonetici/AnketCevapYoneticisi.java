package anketsistemi.yonetici;

import anketsistemi.varlik.Cevap;
import anketsistemi.varlik.Anket;
import anketsistemi.varlik.Soru;
import anketsistemi.veritabani.CevapDAO;
import java.util.List;

public class AnketCevapYoneticisi {
    private CevapDAO cevapDAO;
    
    public AnketCevapYoneticisi() {
        cevapDAO = new CevapDAO();
    }
    
    public boolean cevapGonder(Cevap cevap) {
        return cevapDAO.ekle(cevap);
    }
    
    public List<Cevap> anketCevaplariniGetir(int anketId) {
        return cevapDAO.anketIdIleGetir(anketId);
    }
    
    public List<Cevap> soruCevaplariniGetir(int soruId) {
        return cevapDAO.soruIdIleGetir(soruId);
    }
    
    public boolean cevapSil(int cevapId) {
        return cevapDAO.sil(cevapId);
    }
    
    public void anketSonuclariniGoster(Anket anket, List<Soru> sorular) {
        System.out.println("\n=== " + anket.getBaslik() + " Anket Sonuçları ===");
        
        for (Soru soru : sorular) {
            List<Cevap> cevaplar = soruCevaplariniGetir(soru.getId());
            System.out.println("\nSoru: " + soru.getMetin());
            System.out.println("Toplam Cevap: " + cevaplar.size());
            
            if ("evet_hayir".equals(soru.getTip())) {
                int evetSayisi = 0;
                int hayirSayisi = 0;
                
                for (Cevap cevap : cevaplar) {
                    if ("Evet".equalsIgnoreCase(cevap.getMetin())) {
                        evetSayisi++;
                    } else if ("Hayır".equalsIgnoreCase(cevap.getMetin())) {
                        hayirSayisi++;
                    }
                }
                
                System.out.println("Evet: " + evetSayisi + " (%" + (cevaplar.size() > 0 ? (evetSayisi * 100 / cevaplar.size()) : 0) + ")");
                System.out.println("Hayır: " + hayirSayisi + " (%" + (cevaplar.size() > 0 ? (hayirSayisi * 100 / cevaplar.size()) : 0) + ")");
            }
        }
    }
}