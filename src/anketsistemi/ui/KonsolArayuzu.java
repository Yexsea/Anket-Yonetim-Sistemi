package anketsistemi.ui;

import anketsistemi.varlik.Soru;
import anketsistemi.varlik.Kullanici;
import anketsistemi.varlik.Kategori;
import anketsistemi.varlik.Cevap;
import anketsistemi.varlik.Anket;
import anketsistemi.varlik.*;
import anketsistemi.yonetici.*;
import anketsistemi.veritabani.*;
import java.util.Scanner;
import java.util.List;

public class KonsolArayuzu {
    private Scanner tarayici;
    private AnketYoneticisi anketYoneticisi;
    private AnketCevapYoneticisi anketCevapYoneticisi;
    private KullaniciDAO kullaniciDAO;
    private KategoriDAO kategoriDAO;
    private Kullanici aktifKullanici;
    
    public KonsolArayuzu() {
        tarayici = new Scanner(System.in);
        anketYoneticisi = new AnketYoneticisi();
        anketCevapYoneticisi = new AnketCevapYoneticisi();
        kullaniciDAO = new KullaniciDAO();
        kategoriDAO = new KategoriDAO();
    }
    
    public void baslat() {
        anaMenuGoster();
    }
    
    private void anaMenuGoster() {
        while (true) {
            System.out.println("\n=== ONLINE ANKET SİSTEMİ ===");
            System.out.println("1. Kullanıcı Girişi/Kayıt");
            System.out.println("2. Anket Oluştur");
            System.out.println("3. Anketleri Listele");
            System.out.println("4. Anket Doldur");
            System.out.println("5. Anket Sonuçlarını Gör");
            System.out.println("6. Rapor Oluştur");
            System.out.println("7. Çıkış");
            System.out.print("Seçiminiz: ");
            
            int secim = tamSayiGirisiAl();
            
            switch (secim) {
                case 1:
                    kullaniciIslemleri();
                    break;
                case 2:
                    anketOlustur();
                    break;
                case 3:
                    anketleriListele();
                    break;
                case 4:
                    anketDoldur();
                    break;
                case 5:
                    anketSonuclariniGor();
                    break;
                case 6:
                    raporOlustur();
                    break;
                case 7:
                    System.out.println("Çıkış yapılıyor...");
                    return;
                default:
                    System.out.println("Geçersiz seçim!");
            }
        }
    }
    
    private void kullaniciIslemleri() {
        System.out.println("\n=== KULLANICI İŞLEMLERİ ===");
        System.out.println("1. Giriş Yap");
        System.out.println("2. Kayıt Ol");
        System.out.println("3. Geri Dön");
        System.out.print("Seçiminiz: ");
        
        int secim = tamSayiGirisiAl();
        
        switch (secim) {
            case 1:
                girisYap();
                break;
            case 2:
                kayitOl();
                break;
            case 3:
                break;
            default:
                System.out.println("Geçersiz seçim!");
        }
    }
    
    private void girisYap() {
        System.out.print("\nEposta: ");
        String eposta = tarayici.nextLine();
        System.out.print("Şifre: ");
        String sifre = tarayici.nextLine();
        
        aktifKullanici = kullaniciDAO.epostaIleGetir(eposta);
        if (aktifKullanici != null && aktifKullanici.getSifre().equals(sifre)) {
            System.out.println("Hoş geldiniz, " + aktifKullanici.getTamAd() + "!");
        } else {
            System.out.println("Eposta veya şifre hatalı!");
            aktifKullanici = null;
        }
    }
    
    private void kayitOl() {
        System.out.print("\nAd: ");
        String ad = tarayici.nextLine();
        System.out.print("Soyad: ");
        String soyad = tarayici.nextLine();
        System.out.print("Eposta: ");
        String eposta = tarayici.nextLine();
        System.out.print("Şifre: ");
        String sifre = tarayici.nextLine();
        
        Kullanici mevcutKullanici = kullaniciDAO.epostaIleGetir(eposta);
        if (mevcutKullanici != null) {
            System.out.println("Bu eposta ile zaten kayıtlı kullanıcı var!");
            return;
        }
        
        Kullanici yeniKullanici = new Kullanici(0, ad, soyad, eposta, sifre);
        if (kullaniciDAO.ekle(yeniKullanici)) {
            aktifKullanici = yeniKullanici;
            System.out.println("Kayıt başarılı! Hoş geldiniz, " + ad + "!");
        } else {
            System.out.println("Kayıt başarısız!");
        }
    }
    
    private void anketOlustur() {
        if (aktifKullanici == null) {
            System.out.println("Önce giriş yapmalısınız!");
            return;
        }
        
        System.out.println("\n=== YENİ ANKET OLUŞTUR ===");
        System.out.print("Anket Başlığı: ");
        String baslik = tarayici.nextLine();
        System.out.print("Açıklama: ");
        String aciklama = tarayici.nextLine();
        
        System.out.println("\nKategoriler:");
        List<Kategori> kategoriler = kategoriDAO.tumunuGetir();
        for (int i = 0; i < kategoriler.size(); i++) {
            System.out.println((i + 1) + ". " + kategoriler.get(i).getAd());
        }
        System.out.print("Kategori Seçin (1-" + kategoriler.size() + "): ");
        int kategoriIndeks = tamSayiGirisiAl() - 1;
        
        if (kategoriIndeks < 0 || kategoriIndeks >= kategoriler.size()) {
            System.out.println("Geçersiz kategori seçimi!");
            return;
        }
        
        Kategori secilenKategori = kategoriler.get(kategoriIndeks);
        Anket anket = new Anket(0, baslik, aciklama, aktifKullanici.getId(), secilenKategori.getId());
        
        if (anketYoneticisi.anketEkle(anket)) {
            System.out.println("Anket oluşturuldu! ID: " + anket.getId());
            sorularEkle(anket.getId());
        } else {
            System.out.println("Anket oluşturulamadı!");
        }
    }
    
    private void sorularEkle(int anketId) {
        System.out.println("\n=== SORU EKLEME ===");
        
        int soruSayisi = 0;
        boolean devam = true;
        
        while (devam) {
            soruSayisi++;
            System.out.println("\nSoru " + soruSayisi + ":");
            System.out.print("Soru Metni: ");
            String soruMetni = tarayici.nextLine();
            
            System.out.println("Soru Tipi:");
            System.out.println("1. Metin (açık uçlu)");
            System.out.println("2. Çoktan Seçmeli");
            System.out.println("3. Evet/Hayır");
            System.out.print("Seçiminiz: ");
            int tipSecim = tamSayiGirisiAl();
            
            String soruTipi = "metin";
            switch (tipSecim) {
                case 1:
                    soruTipi = "metin";
                    break;
                case 2:
                    soruTipi = "coktan_secmeli";
                    break;
                case 3:
                    soruTipi = "evet_hayir";
                    break;
                default:
                    soruTipi = "metin";
            }
            
            System.out.print("Zorunlu mu? (1=Evet, 2=Hayır): ");
            boolean zorunluMu = tamSayiGirisiAl() == 1;
            
            Soru soru = new Soru(0, anketId, soruMetni, soruTipi, zorunluMu, soruSayisi);
            if (anketYoneticisi.soruEkle(soru)) {
                System.out.println("Soru eklendi!");
            } else {
                System.out.println("Soru eklenemedi!");
            }
            
            System.out.print("\nBaşka soru eklemek istiyor musunuz? (1=Evet, 2=Hayır): ");
            devam = tamSayiGirisiAl() == 1;
        }
        
        System.out.println("Toplam " + soruSayisi + " soru eklendi.");
    }
    
    private void anketleriListele() {
    System.out.println("\n=== ANKET LİSTESİ ===");
    List<Anket> anketler = anketYoneticisi.tumAnketleriGetir();
    
    if (anketler.isEmpty()) {
        System.out.println("Henüz anket bulunmuyor.");
        return;
    }
    
    System.out.println("Toplam " + anketler.size() + " anket bulundu:");
    for (int i = 0; i < anketler.size(); i++) {
        Anket anket = anketler.get(i);
        List<Soru> sorular = anketYoneticisi.anketSorulariniGetir(anket.getId());
        System.out.println((i + 1) + ". " + anket.getBaslik() + 
                         " (" + sorular.size() + " soru) - Kategori: " + 
                         (anket.getKategori() != null ? anket.getKategori().getAd() : "Belirsiz"));
    }
}
    
    private void anketDoldur() {
        System.out.println("\n=== ANKET DOLDUR ===");
        List<Anket> anketler = anketYoneticisi.tumAnketleriGetir();
        
        if (anketler.isEmpty()) {
            System.out.println("Henüz anket bulunmuyor.");
            return;
        }
        
        for (int i = 0; i < anketler.size(); i++) {
            System.out.println((i + 1) + ". " + anketler.get(i).getBaslik());
        }
        
        System.out.print("Anket numarasını seçin: ");
        int secim = tamSayiGirisiAl();
        
        if (secim > 0 && secim <= anketler.size()) {
            anketiDoldur(anketler.get(secim - 1).getId());
        } else {
            System.out.println("Geçersiz seçim!");
        }
    }
    
    private void anketiDoldur(int anketId) {
        Anket anket = anketYoneticisi.anketGetir(anketId);
        if (anket == null) {
            System.out.println("Anket bulunamadı!");
            return;
        }
        
        System.out.println("\n=== ANKET: " + anket.getBaslik() + " ===");
        System.out.println(anket.getAciklama());
        
        List<Soru> sorular = anketYoneticisi.anketSorulariniGetir(anketId);
        
        for (Soru soru : sorular) {
            System.out.println("\n" + soru.getSiraNo() + ". " + soru.getMetin());
            
            if (soru.isZorunluMu()) {
                System.out.print("(Zorunlu) ");
            }
            
            switch (soru.getTip()) {
                case "metin":
                    System.out.print("Cevabınız: ");
                    break;
                case "coktan_secmeli":
                    System.out.println("A) Seçenek 1");
                    System.out.println("B) Seçenek 2");
                    System.out.println("C) Seçenek 3");
                    System.out.println("D) Seçenek 4");
                    System.out.print("Cevabınız (A/B/C/D): ");
                    break;
                case "evet_hayir":
                    System.out.print("Cevabınız (Evet/Hayır): ");
                    break;
            }
            
            String cevap = tarayici.nextLine();
            
            if (soru.isZorunluMu() && (cevap == null || cevap.trim().isEmpty())) {
                System.out.println("Bu soru zorunludur!");
                continue;
            }
            
            Integer kullaniciId = aktifKullanici != null ? aktifKullanici.getId() : null;
            Cevap yeniCevap = new Cevap(0, anketId, soru.getId(), kullaniciId, cevap);
            anketCevapYoneticisi.cevapGonder(yeniCevap);
        }
        
        System.out.println("\nAnketi doldurduğunuz için teşekkür ederiz!");
    }
    
    private void anketSonuclariniGor() {
        System.out.println("\n=== ANKET SONUÇLARI ===");
        List<Anket> anketler = anketYoneticisi.tumAnketleriGetir();
        
        if (anketler.isEmpty()) {
            System.out.println("Henüz anket bulunmuyor.");
            return;
        }
        
        for (int i = 0; i < anketler.size(); i++) {
            System.out.println((i + 1) + ". " + anketler.get(i).getBaslik());
        }
        
        System.out.print("Sonuçlarını görmek istediğiniz anket numarasını seçin: ");
        int secim = tamSayiGirisiAl();
        
        if (secim > 0 && secim <= anketler.size()) {
            anketSonuclariniGoster(anketler.get(secim - 1).getId());
        } else {
            System.out.println("Geçersiz seçim!");
        }
    }
    
    private void anketSonuclariniGoster(int anketId) {
        Anket anket = anketYoneticisi.anketGetir(anketId);
        if (anket == null) {
            System.out.println("Anket bulunamadı!");
            return;
        }
        
        List<Soru> sorular = anketYoneticisi.anketSorulariniGetir(anketId);
        anketCevapYoneticisi.anketSonuclariniGoster(anket, sorular);
    }
    
    private void raporOlustur() {
        System.out.println("\n=== RAPOR OLUŞTUR ===");
        System.out.println("1. Genel Anket Raporu (TXT)");
        System.out.println("2. Genel Anket Raporu (CSV)");
        System.out.println("3. Geri Dön");
        System.out.print("Seçiminiz: ");
        
        int secim = tamSayiGirisiAl();
        
        switch (secim) {
            case 1:
                String rapor = anketYoneticisi.raporOlustur();
                System.out.println("\n" + rapor);
                break;
            case 2:
                String csvRapor = anketYoneticisi.raporOlustur("CSV");
                System.out.println("\nCSV Rapor:\n" + csvRapor);
                break;
            case 3:
                break;
            default:
                System.out.println("Geçersiz seçim!");
        }
    }
    
    private int tamSayiGirisiAl() {
        try {
            return Integer.parseInt(tarayici.nextLine());
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}