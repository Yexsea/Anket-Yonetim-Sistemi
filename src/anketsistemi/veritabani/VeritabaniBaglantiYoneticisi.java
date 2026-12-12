package anketsistemi.veritabani;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class VeritabaniBaglantiYoneticisi {

    private static final String VARSAYILAN_URL =
            "jdbc:sqlserver://localhost:1433;databaseName=AnketSistemi;encrypt=true;trustServerCertificate=true";
    private static final String VARSAYILAN_KULLANICI = "anket_user";
    private static final String VARSAYILAN_SIFRE = "";

    private static VeritabaniBaglantiYoneticisi ornek;
    private boolean simulasyonModu = false;

    private VeritabaniBaglantiYoneticisi() {
    }

    public static VeritabaniBaglantiYoneticisi getOrnek() {
        if (ornek == null) {
            ornek = new VeritabaniBaglantiYoneticisi();
        }
        return ornek;
    }

    private static String ortamDegiskeniAl(String anahtar, String varsayilanDeger) {
        String deger = System.getenv(anahtar);
        if (deger == null || deger.trim().isEmpty()) {
            return varsayilanDeger;
        }
        return deger.trim();
    }

    public Connection baglantiAl() throws SQLException {
        String url = ortamDegiskeniAl("ANKET_DB_URL", VARSAYILAN_URL);
        String kullanici = ortamDegiskeniAl("ANKET_DB_USER", VARSAYILAN_KULLANICI);
        String sifre = System.getenv("ANKET_DB_PASS") != null ? System.getenv("ANKET_DB_PASS") : VARSAYILAN_SIFRE;

        try {
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            Connection conn = DriverManager.getConnection(url, kullanici, sifre);
            simulasyonModu = false;
            return conn;
        } catch (ClassNotFoundException e) {
            System.out.println("JDBC Driver bulunamadı, simülasyon moduna geçiliyor...");
            simulasyonModu = true;
            throw new SQLException("JDBC Driver bulunamadı", e);
        } catch (SQLException e) {
            System.out.println("SQL Server bağlantısı kurulamadı, simülasyon moduna geçiliyor...");
            simulasyonModu = true;
            throw e;
        }
    }

    public boolean isSimulasyonModu() {
        return simulasyonModu;
    }
}
