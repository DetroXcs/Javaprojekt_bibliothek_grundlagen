package de.drvbund.lernlabit.biblio;

import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class BiblioDaten {

	public static List<Buecher> findeBuch(String eingabe) {
		List<Buecher> gefundeneBuecher = new ArrayList<Buecher>();
		String sql = "SELECT * FROM tbl_buecher Where titel LIKE ?";

		try (Connection connection = DBConnection.getDC().getConnection();
				PreparedStatement ps = connection.prepareStatement(sql);) {
			ps.setString(1, eingabe + "%");
			ResultSet rs = ps.executeQuery();
			while (rs.next()) {

				Buecher buch = new Buecher();
				buch.setAusgeliehen(rs.getInt("ausgeliehen"));
				buch.setAusleiher_id(rs.getInt("ausleiher_id"));
				buch.setAutor(rs.getString("autor"));
				buch.setId(rs.getInt("id"));
				buch.setJahr(rs.getInt("jahr"));
				buch.setPreis(rs.getDouble("preis"));
				buch.setTitel(rs.getString("titel"));

				gefundeneBuecher.add(buch);

			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return gefundeneBuecher;
	}

	public static List<Buecher> gebeAlleBuecher() {
		String sql = "SELECT * FROM tbl_buecher";
		List<Buecher> meineBuecher = new ArrayList<>();
		try (Connection connection = DBConnection.getDC().getConnection();
				Statement s = connection.createStatement();
				ResultSet rs = s.executeQuery(sql)) {

			while (rs.next()) {
				Buecher buch = new Buecher(rs.getString("titel"), rs.getString("autor"), rs.getInt("jahr"),
						rs.getDouble("preis"));
				buch.setId(rs.getInt("id"));
				buch.setAusgeliehen(rs.getInt("ausgeliehen"));
				buch.setAusleiher_id(rs.getInt("ausleiher_id"));

				meineBuecher.add(buch);
			}
		} catch (SQLException e) {
			e.printStackTrace();
			return null;
		}
		return meineBuecher;
	}
	
	public static List<BiblioNutzer> gebealleNutzer(){
		String sql = "SELECT * from tbl_ausleiher";
		List<BiblioNutzer> meineNutzer = new ArrayList<>();
		try (Connection connection = DBConnection.getDC().getConnection();
				Statement s = connection.createStatement();
				ResultSet rs = s.executeQuery(sql)) {

			while (rs.next()) {
				BiblioNutzer nutzer = new BiblioNutzer();
				nutzer.setAusleiher_id(rs.getInt("ausleiher_id"));
				nutzer.setEmail(rs.getString("email"));
				nutzer.setNachname(rs.getString("nachname"));
				nutzer.setVorname(rs.getString("vorname"));

				meineNutzer.add(nutzer);
			}
		} catch (SQLException e) {
			e.printStackTrace();
			return null;
		}
		return meineNutzer;
	}

	public static boolean buchAnlegen(Buecher buch) {
		String sql = " INSERT INTO tbl_buecher (titel, autor, jahr, preis, ausgeliehen) VALUES (?,?,?,?,?)";
		try (Connection connection = DBConnection.getDC().getConnection();
				PreparedStatement ps = connection.prepareStatement(sql)) {

			ps.setString(1, buch.getTitel());
			ps.setString(2, buch.getAutor());
			ps.setInt(3, buch.getJahr());
			ps.setDouble(4, buch.getPreis());
			ps.setInt(5, buch.getAusgeliehen());

			int ausgefuehlt = ps.executeUpdate();
			return ausgefuehlt > 0;

		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}

	}

	public static boolean buchAktualisieren(Buecher buch) {
		String sql = "UPDATE tbl_buecher SET titel = ?, autor = ?, jahr = ?, preis = ?, ausgeliehen = ?";
		try (Connection connection = DBConnection.getDC().getConnection();
				PreparedStatement ps = connection.prepareStatement(sql)) {

			ps.setString(1, buch.getTitel());
			ps.setString(2, buch.getAutor());
			ps.setInt(3, buch.getJahr());
			ps.setDouble(4, buch.getPreis());
			ps.setInt(5, buch.getAusgeliehen());

			int ausgefuehlt = ps.executeUpdate();
			return ausgefuehlt > 0;
		} catch (SQLException e) {
			e.printStackTrace();
			return false;

		}

	}

	public static boolean buchLoeschen(int id) {
		String sql = "DELETE FROM tbl_buecher WHERE id = ?";
		try (Connection connection = DBConnection.getDC().getConnection();
				PreparedStatement ps = connection.prepareStatement(sql)) {

			ps.setInt(1, id);
			int ausgefuehlt = ps.executeUpdate();

			return ausgefuehlt > 0;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}

	}
	
	public static boolean buchAusleihen(int buchid, int nutzerid) {
		String sql = "UPDATE tbl_buecher SET ausleiher_id = ?, ausgeliehen = 1 WHERE id = ?";
		try(Connection connection = DBConnection.getDC().getConnection();
				PreparedStatement ps = connection.prepareStatement(sql)){
				
			ps.setInt(1, nutzerid);
			ps.setInt(2, buchid);
			
			int geliehen = ps.executeUpdate();
			
			return geliehen > 0;
				}catch(SQLException e) {
					e.printStackTrace();
					return false;
				}
	}
	
	public static boolean buchZurueck(int buchid) {
		String sql = "UPDATE tbl_buecher SET ausleiher_id = null, ausgeliehen = 0 WHERE id = ?";
		try(Connection connection = DBConnection.getDC().getConnection();
				PreparedStatement ps = connection.prepareStatement(sql)){
				
			ps.setInt(1, buchid);
			
			int geliehen = ps.executeUpdate();
			
			return geliehen > 0;
				}catch(SQLException e) {
					e.printStackTrace();
					return false;
				}
	}

	public static BiblioMitarbeiter istPasswort(String mit, String pw) {
		String sql = "SELECT * FROM tbl_mitarbeiter WHERE benutzername = ? AND passwort = ?";
		try (Connection connection = DBConnection.getDC().getConnection();
				PreparedStatement ps = connection.prepareStatement(sql)) {

			ps.setString(1, mit);
			ps.setString(2, pw);
			ResultSet rs = ps.executeQuery();

			if (rs.next()) {

				BiblioMitarbeiter m = new BiblioMitarbeiter();
				m.setId(rs.getInt("mitarbeiter_id"));
				m.setVoranme(rs.getString("vorname"));
				m.setNachname(rs.getString("nachname"));
				m.setPasswort(rs.getString("passwort"));
				m.setBenutzername(rs.getString("benutzername"));
				return m;
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return null;
	}

	public static BiblioNutzer istPasswortNutzer(String mit, int id) {
		String sql = "SELECT * FROM tbl_ausleiher WHERE vorname = ? AND ausleiher_id = ?";
		try (Connection connection = DBConnection.getDC().getConnection();
				PreparedStatement ps = connection.prepareStatement(sql)) {

			ps.setString(1, mit);
			ps.setInt(2, id);
			ResultSet rs = ps.executeQuery();

			if (rs.next()) {

				BiblioNutzer n = new BiblioNutzer();
				
				n.setAusleiher_id(rs.getInt("ausleiher_id"));
				n.setEmail(rs.getNString("email"));
				n.setNachname(rs.getString("nachname"));
				n.setVorname(rs.getString("vorname"));
				return n;
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return null;
	}
	
	public static List<Buecher> meineAusgeliehenenBuecher(int nutzerid) {
		List<Buecher> meineBuecher = new ArrayList<Buecher>();
		String sql = "SELECT* FROM tbl_buecher WHERE ausleiher_id = ?";
		try (Connection connection = DBConnection.getDC().getConnection();
				PreparedStatement ps = connection.prepareStatement(sql)) {

			ps.setInt(1, nutzerid);
			ResultSet rs = ps.executeQuery();
			
			while(rs.next()) {
				Buecher buch = new Buecher(rs.getString("titel"), rs.getString("autor"), rs.getInt("jahr"),
						rs.getDouble("preis"));
				buch.setId(rs.getInt("id"));
				buch.setAusgeliehen(rs.getInt("ausgeliehen"));
				buch.setAusleiher_id(rs.getInt("ausleiher_id"));

				meineBuecher.add(buch);
			}
			return meineBuecher;
			
		}catch(SQLException e) {
			e.printStackTrace();
			return null;
		}
	}
	
	public static boolean nutzerAnlegen(BiblioNutzer nutzer) {
		String sql = " INSERT INTO tbl_buecher (titel, autor, jahr, preis, ausgeliehen) VALUES (?,?,?,?,?)";
		try (Connection connection = DBConnection.getDC().getConnection();
				PreparedStatement ps = connection.prepareStatement(sql)) {

			ps.setString(1, buch.getTitel());
			ps.setString(2, buch.getAutor());
			ps.setInt(3, buch.getJahr());
			ps.setDouble(4, buch.getPreis());
			ps.setInt(5, buch.getAusgeliehen());

			int ausgefuehlt = ps.executeUpdate();
			return ausgefuehlt > 0;

		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}

	}
	

}
