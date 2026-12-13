package id.ac.uniska.pbo2.sirental.config;

import java.io.IOException;
import java.io.Reader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

/** Membaca konfigurasi lokal dan membuka koneksi JDBC. */
public final class Database {
    private static final Path FILE_KONFIGURASI = Path.of("config.properties");
    private Database() { }

    public static Connection getConnection() throws SQLException {
        Properties p = new Properties();
        if (!Files.exists(FILE_KONFIGURASI)) {
            throw new IllegalStateException("config.properties tidak ditemukan. Salin config.example.properties menjadi config.properties lalu sesuaikan kredensial MySQL.");
        }
        try (Reader reader = Files.newBufferedReader(FILE_KONFIGURASI)) {
            p.load(reader);
        } catch (IOException e) {
            throw new IllegalStateException("Gagal membaca config.properties: " + e.getMessage(), e);
        }
        String url = p.getProperty("db.url", "").trim();
        String user = p.getProperty("db.user", "").trim();
        String password = p.getProperty("db.password", "");
        if (url.isEmpty() || user.isEmpty()) throw new IllegalStateException("db.url dan db.user wajib diisi pada config.properties.");
        return DriverManager.getConnection(url, user, password);
    }
}
