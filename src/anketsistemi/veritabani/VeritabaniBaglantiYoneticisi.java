package anketsistemi.veritabani;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class VeritabaniBaglantiYoneticisi {
    
    private static final String URL = "jdbc:sqlserver://YAKISHIYUNUSEMRE:1433;databaseName=AnketSistemi;encrypt=true;trustServerCertificate=true";
    private static final String KULLANICI = "sa";
    private static final String SIFRE = "123456";
    
    private static VeritabaniBaglantiYoneticisi ornek;
    private boolean simülasyonModu = false;
    
    private VeritabaniBaglantiYoneticisi() {
    }
    
    public static VeritabaniBaglantiYoneticisi getOrnek() {
        if (ornek == null) {
            ornek = new VeritabaniBaglantiYoneticisi();
        }
        return ornek;
    }
    
    public Connection baglantiAl() throws SQLException {
        try {
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            Connection conn = DriverManager.getConnection(URL, KULLANICI, SIFRE);
            simülasyonModu = false;
            return conn;
        } catch (ClassNotFoundException e) {
            System.out.println("JDBC Driver bulunamadı, simülasyon moduna geçiliyor...");
            simülasyonModu = true;
            throw new SQLException("JDBC Driver bulunamadı", e);
        } catch (SQLException e) {
            System.out.println("SQL Server bağlantısı kurulamadı, simülasyon moduna geçiliyor...");
            simülasyonModu = true;
            throw e;
        }
    }
    
    public boolean isSimülasyonModu() {
        return simülasyonModu;
    }
}