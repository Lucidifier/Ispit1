import java.sql.*;

public class Main {
    private static void main(String...args) {

    }

    private static void addPolaznik(String ime, String prezime) {
        try {
            Connection conn = JdbcUtil.getConnection();
            String sql = "{call addPolaznik(?, ?)}";
            CallableStatement stmt = conn.prepareCall(sql);
            stmt.setString(1, ime);
            stmt.setString(2, prezime);
            stmt.execute();
            System.out.println("Polaznik " +ime + " " +prezime + " uspjesno dodan.");
        }catch (SQLException e) {
            System.err.println("Greška prilikom spajanja na bazu podataka:");
            e.printStackTrace();
        }
    }


}
