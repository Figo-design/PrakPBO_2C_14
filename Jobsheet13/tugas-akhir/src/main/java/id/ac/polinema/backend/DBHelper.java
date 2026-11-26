package id.ac.polinema.backend;

import java.sql.*;

public class DBHelper {
    // Sesuaikan dengan pengaturan PostgreSQL di komputer Anda
    private static final String URL = "jdbc:postgresql://localhost:5432/pbo_proyek";
    private static final String USER = "postgres";
    private static final String PASS = "10091969";

    // Method reusable untuk membuka koneksi
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }

    // Mengisi tanda tanya (?) pada query secara berurutan
    private static void isiParameter(PreparedStatement ps, Object... params) throws SQLException {
        for (int i = 0; i < params.length; i++) {
            ps.setObject(i + 1, params[i]);
        }
    }

    // INSERT lalu mengembalikan id yang dibuat otomatis oleh database (SERIAL)
    public static int insertQueryGetId(String sql, Object... params) {
        try (Connection c = getConnection();
             PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            isiParameter(ps, params);
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                return rs.next() ? rs.getInt(1) : -1;
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return -1;
        }
    }

    // UPDATE atau DELETE, mengembalikan true jika berhasil
    public static boolean executeQuery(String sql, Object... params) {
        try (Connection c = getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            isiParameter(ps, params);
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}