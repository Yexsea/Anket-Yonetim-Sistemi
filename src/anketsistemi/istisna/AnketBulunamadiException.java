package anketsistemi.istisna;

public class AnketBulunamadiException extends Exception {
    public AnketBulunamadiException(String mesaj) {
        super(mesaj);
    }
    
    public AnketBulunamadiException(int anketId) {
        super("Anket bulunamadı: ID = " + anketId);
    }
}