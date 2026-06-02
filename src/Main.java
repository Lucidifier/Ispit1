import java.sql.*;

public class Main {
    public static void main(String...args) {


        //addPolaznik("Nitko", "Nitkovic");
        //addPolaznik("Mali", "Odsusjeda");

        //addProgramObrazovanja("Java", 100);
        //addProgramObrazovanja("SQL", 10);

        //upisPolaznika("Nitko", "Nikic", "Java");

        ispisPolaznikaZaPO("Java");

    }

    private static void addPolaznik(String ime, String prezime) {
        try(Connection conn = JdbcUtil.getConnection()) {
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

    private static void addProgramObrazovanja(String naziv, int csvet) {
        try(Connection conn = JdbcUtil.getConnection()) {
            String sql = "{call addProgramObrazovanja(?, ?)}";
            CallableStatement stmt = conn.prepareCall(sql);
            stmt.setString(1, naziv);
            stmt.setInt(2, csvet);
            stmt.execute();
            System.out.println("Program obrazovanja " +naziv+ " je dodan.");
        }catch (SQLException e) {
            System.err.println("Greška prilikom spajanja na bazu podataka:");
            e.printStackTrace();
        }
    }

    public static void upisPolaznika(String ime, String prezime, String nazivPO) {
        try(Connection conn = JdbcUtil.getConnection()) {
            String sql = "{call upisPolaznika2(?, ?, ?)}";
            CallableStatement stmt = conn.prepareCall(sql);
            stmt.setString(1, ime);
            stmt.setString(2, prezime);
            stmt.setString(3, nazivPO);
            stmt.execute();
            System.out.println("Polaznik " +ime+ " " +prezime+ " je dodan u preogram obrazovanja " + nazivPO);
        }catch (SQLException e) {
            System.err.println("Greška prilikom spajanja na bazu podataka:");
            e.printStackTrace();
        }
    }

    public static void prebacivanjePolaznika(String ime, String prezime, String stariPO, String noviPO) {
        try( Connection conn = JdbcUtil.getConnection()) {
            String sql = "{call prebacivanjePolaznika2(?, ?, ?, ?)}";
            CallableStatement stmt = conn.prepareCall(sql);
            stmt.setString(1, ime);
            stmt.setString(2, prezime);
            stmt.setString(3, stariPO);
            stmt.setString(4, noviPO);
            stmt.execute();
            System.out.println("Polaznik " +ime+ " " +prezime+ " je prebacen sa programa " +stariPO+ " na program " +noviPO);
        }catch (SQLException e) {
            System.err.println("Greška prilikom spajanja na bazu podataka:");
            e.printStackTrace();
        }
    }

    public static void ispisPolaznikaZaPO(String nazivPO) {
        try(Connection conn = JdbcUtil.getConnection()) {
            String sql = "{call ispisPolaznikaZaPO(?)}";
            CallableStatement stmt = conn.prepareCall(sql);
            stmt.setString(1, nazivPO);
            ResultSet rs = stmt.executeQuery();
            while(rs.next()) {
                System.out.println(rs.getString("Ime") + " " + rs.getString("Prezime") + " "
                + rs.getString("Naziv") + " " + rs.getInt("CSVET"));
            }
        }catch (SQLException e) {
            System.err.println("Greška prilikom spajanja na bazu podataka:");
            e.printStackTrace();
        }
    }
}
