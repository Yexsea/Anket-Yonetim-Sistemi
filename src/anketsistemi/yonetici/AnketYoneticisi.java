package anketsistemi.yonetici;

import anketsistemi.varlik.Anket;
import anketsistemi.varlik.Soru;
import anketsistemi.arayuz.Raporlanabilir;
import anketsistemi.veritabani.AnketDAO;
import anketsistemi.veritabani.SoruDAO;
import java.util.List;

public class AnketYoneticisi implements Raporlanabilir {
    private AnketDAO anketDAO;
    private SoruDAO soruDAO;
    
    public AnketYoneticisi() {
        anketDAO = new AnketDAO();
        soruDAO = new SoruDAO();
    }
    
    public boolean anketEkle(Anket anket) {
        return anketDAO.ekle(anket);
    }
    
    public List<Anket> tumAnketleriGetir() {
        return anketDAO.tumunuGetir();
    }
    
    public Anket anketGetir(int id) {
        return anketDAO.idIleGetir(id);
    }
    
    public boolean anketGuncelle(Anket anket) {
        return anketDAO.guncelle(anket);
    }
    
    public boolean anketSil(int id) {
        return anketDAO.sil(id);
    }
    
    public boolean soruEkle(Soru soru) {
        return soruDAO.ekle(soru);
    }
    
    public List<Soru> anketSorulariniGetir(int anketId) {
        return soruDAO.anketIdIleGetir(anketId);
    }
    
    @Override
    public String raporOlustur() {
        List<Anket> anketler = tumAnketleriGetir();
        StringBuilder rapor = new StringBuilder();
        rapor.append("ANKET RAPORU\n");
        rapor.append("===============\n");
        rapor.append("Toplam Anket Sayısı: ").append(anketler.size()).append("\n");
        
        for (Anket anket : anketler) {
            List<Soru> sorular = anketSorulariniGetir(anket.getId());
            rapor.append("\nAnket: ").append(anket.getBaslik())
                 .append("\nSoru Sayısı: ").append(sorular.size())
                 .append("\nOluşturulma Tarihi: ").append(anket.getOlusturulmaTarihi())
                 .append("\n");
        }
        
        return rapor.toString();
    }
    
    @Override
    public String raporOlustur(String format) {
        String rapor = raporOlustur();
        
        if ("HTML".equalsIgnoreCase(format)) {
            return "<html><body><pre>" + rapor + "</pre></body></html>";
        } else if ("CSV".equalsIgnoreCase(format)) {
            List<Anket> anketler = tumAnketleriGetir();
            StringBuilder csv = new StringBuilder();
            csv.append("Anket ID,Başlık,Açıklama,Soru Sayısı\n");
            
            for (Anket anket : anketler) {
                List<Soru> sorular = anketSorulariniGetir(anket.getId());
                csv.append(anket.getId()).append(",")
                   .append(anket.getBaslik()).append(",")
                   .append(anket.getAciklama()).append(",")
                   .append(sorular.size()).append("\n");
            }
            
            return csv.toString();
        }
        
        return rapor;
    }
}