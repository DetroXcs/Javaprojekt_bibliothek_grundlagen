package de.drvbund.lernlabit.biblio;

import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.lang.reflect.Parameter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class BiblioDaten {

	/**
	 * Sucht Bücher anhand eines Teilstrings im Titel oder Autor.
	 * 
	 * @param eingabe Der Text, nach dem in der Datenbank gesucht werden soll.
	 * @return Eine Liste mit allen gefundenen {@link Buecher}-Objekten.
	 */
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

	/**
	 * Ruft alle in der Datenbank gespeicherten Bücher ab und wandelt sie in Objekte
	 * um.
	 * 
	 * @return Eine {@link List} mit allen {@link Buecher}-Objekten. Gibt eine leere
	 *         Liste zurück, wenn keine Bücher vorhanden sind.
	 */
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
		}
		return meineBuecher;
	}

	/**
	 * Ruft alle in der Datenbank gespeicherten Nutzer ab und wandelt diese in
	 * Objekte um.
	 * 
	 * @return Eine {@link List} mit allen {@link BiblioNutzer} Objekten. Gibt eine
	 *         leere Liste zurück, sofern keine Nutzer vorhanden sind.
	 */

	public static List<BiblioNutzer> gebealleNutzer() {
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
		}
		return meineNutzer;
	}

	/**
	 * erstellt ein neues Buch in der Datenbank.
	 * 
	 * @param buch das {@link Buecher}-Objekt welches in der Datenbank gespeichert
	 *             werden soll.
	 * @return die Methode gibt {@code true} zurück, sofern in der Datenbank ein
	 *         Update durchgeführt wurde, ansonsten kommt ein {@code false} zurück
	 */
	public static boolean buchAnlegen(Buecher buch) {
		String sql = " INSERT INTO tbl_buecher (titel, autor, jahr, preis, ausgeliehen) VALUES (?,?,?,?,?)";
		try (Connection connection = DBConnection.getDC().getConnection();
				PreparedStatement ps = connection.prepareStatement(sql)) {

			ps.setString(1, buch.getTitel());
			ps.setString(2, buch.getAutor());
			ps.setInt(3, buch.getJahr());
			ps.setDouble(4, buch.getPreis());
			ps.setInt(5, buch.getAusgeliehen());

			int effekt = ps.executeUpdate();
			return effekt > 0;

		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
	}

	/**
	 * Ändert Werte von vorhandenen Büchern in der Datenbank.
	 * 
	 * @param buch das {@link Buecher}-Objekt, welches eine Änderung erhalten soll.
	 * @return {@code true}, sofern das Buch aktualisiert werden konnte.
	 */
	public static boolean buchAktualisieren(Buecher buch) {
		String sql = "UPDATE tbl_buecher SET titel = ?, autor = ?, jahr = ?, preis = ?, ausgeliehen = ? WHERE id = ?";
		try (Connection connection = DBConnection.getDC().getConnection();
				PreparedStatement ps = connection.prepareStatement(sql)) {

			ps.setString(1, buch.getTitel());
			ps.setString(2, buch.getAutor());
			ps.setInt(3, buch.getJahr());
			ps.setDouble(4, buch.getPreis());
			ps.setInt(5, buch.getAusgeliehen());
			ps.setInt(6, buch.getId());

			int rows = ps.executeUpdate();
			return rows > 0;
		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
	}

	/**
	 * Löscht ein Buch dauerhaft aus der Datenbank.
	 * 
	 * @param id Die Primärschlüssel-ID des zu löschenden Buches.
	 * @return Sofern das Buch aus der Datenbank gelöscht werden konnte
	 *         {@code true}, war keine Löschung möglich wirft sie ein {@code false}.
	 */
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

	/**
	 * Leiht ein Buch aus der Datenbank aus und markiert dies in der Datenbank als
	 * verliehen.
	 * <p>
	 * Verändert den Wert von ausgeliehen auf 1 in der Datenbank, sofern etwas
	 * geliehen wurde.
	 * </p>
	 * 
	 * @param buchid   die Primärschlüssel-ID des Buches, welches geliehen werden
	 *                 soll.
	 * @param nutzerid der Foreignschlüssel des Nutzers, welcher das Buch ausleiht.
	 * @return Gibt ein {@code true} sofern ein Buch geliehen werden konnte, sollte
	 *         es nicht der Fall sein kommt ein {@code false} zurück.
	 */
	public static boolean buchAusleihen(int buchid, int nutzerid) {
		String sql = "UPDATE tbl_buecher SET ausleiher_id = ?, ausgeliehen = 1 WHERE id = ?";
		try (Connection connection = DBConnection.getDC().getConnection();
				PreparedStatement ps = connection.prepareStatement(sql)) {

			ps.setInt(1, nutzerid);
			ps.setInt(2, buchid);

			int geliehen = ps.executeUpdate();

			return geliehen > 0;
		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
	}

	/**
	 * Nimmt ein ausgeliehenes Buch zurück und vermerkt das in der Datenbank.
	 * <p>
	 * Der Nutzer wird in der Datenbank wieder ausgetragen und das Buch ist wieder
	 * frei und wird auf {@code null} gesetzt.
	 * </p>
	 * 
	 * @param buchid ID Primärschlüssel des Buches, welches zurückgegeben werden
	 *               soll.
	 * @return Gibt ein {@code true} sofern ein Buch zurück gegeben werden konnte,
	 *         sollte es nicht der Fall sein kommt ein {@code false} zurück.
	 */
	public static boolean buchZurueck(int buchid) {
		String sql = "UPDATE tbl_buecher SET ausleiher_id = null, ausgeliehen = 0 WHERE id = ?";
		try (Connection connection = DBConnection.getDC().getConnection();
				PreparedStatement ps = connection.prepareStatement(sql)) {

			ps.setInt(1, buchid);

			int geliehen = ps.executeUpdate();

			return geliehen > 0;
		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
	}

	/**
	 * Überprüft ob der Mitarbeiter und das Passwort übereinstimmen.
	 * <p>
	 * Schaut in der Datenbank ob der Benutzername und das Passwort in der gleiche
	 * Zeile übereinstimmt.
	 * </p>
	 * 
	 * @param mit der Benutzername des Mitarbeiters
	 * @param pw  das Passwort welches eingeben wird
	 * @return Gibt das {@link BiblioMitarbeiter}-Objekt mit den Informationen des
	 *         Mitarbeiters zurück, wenn das Passwort stimmt. Ohne Übereinstimmt
	 *         kommt ein {@code null} zurück.
	 */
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

	/**
	 * Überprüft ob der Nutzer und die Nutzer-ID übereinstimmen.
	 * <p>
	 * Schaut in der Datenbank ob der Benutzername und die Nutzer-ID in der gleiche
	 * Zeile übereinstimmen.
	 * </p>
	 * 
	 * @param mit der Benutzername des Nutzers
	 * @param id  die Nutzer-ID des Nutzers
	 * @return Gibt das {@link BiblioNutzer}-Objekt mit den Informationen des
	 *         Nutzers zurück, wenn die ID stimmt. Ohne Übereinstimmung kommt ein
	 *         {@code null} zurück.
	 */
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

	/**
	 * Erstellt eine {@link List} für alle ausgeliehenen Bücher, eines Benutzers.
	 * 
	 * @param Nutzerid die ID (Primärschlüssel) des Nutzers.
	 * @return Die {@link List} mit allen Büchern die dem Nutzer zugeordnet werden
	 *         konnten. Gibt es keine Bücher, dann wird eine {@link List}
	 *         zurückgeben, die leer ist.
	 */
	public static List<Buecher> meineAusgeliehenenBuecher(int nutzerid) {
		List<Buecher> meineBuecher = new ArrayList<Buecher>();
		String sql = "SELECT* FROM tbl_buecher WHERE ausleiher_id = ?";
		try (Connection connection = DBConnection.getDC().getConnection();
				PreparedStatement ps = connection.prepareStatement(sql)) {

			ps.setInt(1, nutzerid);
			ResultSet rs = ps.executeQuery();

			while (rs.next()) {
				Buecher buch = new Buecher(rs.getString("titel"), rs.getString("autor"), rs.getInt("jahr"),
						rs.getDouble("preis"));
				buch.setId(rs.getInt("id"));
				buch.setAusgeliehen(rs.getInt("ausgeliehen"));
				buch.setAusleiher_id(rs.getInt("ausleiher_id"));

				meineBuecher.add(buch);
			}
			return meineBuecher;

		} catch (SQLException e) {
			e.printStackTrace();
			return meineBuecher;
		}
	}

	/**
	 * erstellt einen neuen Nutzer in der Datenbank.
	 * @param Nutzer das fertige {@link BiblioNutzer}-Objekt welches in die Datenbank aufgenommen werden soll.
	 * @return Gibt ein {@code true} sofern ein neuer Nutzer angelegt werden konnte, sollte dies nicht der Fall sein kommt ein {@code false} zurück.
	 */
	public static boolean nutzerAnlegen(BiblioNutzer nutzer) {
		String sql = " INSERT INTO tbl_ausleiher (vorname, nachname, email) VALUES (?,?,?)";
		try (Connection connection = DBConnection.getDC().getConnection();
				PreparedStatement ps = connection.prepareStatement(sql)) {

			ps.setString(1, nutzer.getVorname() );
			ps.setString(2, nutzer.getNachname() );
			ps.setString(3, nutzer.getEmail());

			int ausgefuehlt = ps.executeUpdate();
			return ausgefuehlt > 0;

		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
	}

	public static boolean mitarbeiterAnlegen(BiblioMitarbeiter mitarbeiter) {
		String sql = " INSERT INTO tbl_mitarbeiter (vorname, nachname, benutzername, passwort) VALUES (?,?,?,?)";
		try (Connection connection = DBConnection.getDC().getConnection();
				PreparedStatement ps = connection.prepareStatement(sql)) {

			ps.setString(1, mitarbeiter.getVoranme());
			ps.setString(2, mitarbeiter.getNachname());
			ps.setString(3, mitarbeiter.getBenutzername());
			ps.setString(4, mitarbeiter.getPasswort());

			int ausgefuehlt = ps.executeUpdate();
			return ausgefuehlt > 0;

		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
		/**
		 * löscht einen Nutzer aus der Datenbank.
		 * 
		 * @param id der Primärschlüssel ID wird als int übergeben.
		 * @return Gibt {@code true} zurück sofern ein Nutzer gelöscht werden konnte,
		 *         ist eine Löschung nicht möglich kommt ein {@code false} zurück.
		 */
	}

	public static boolean nutzerLoeschen(int id) {
		String sql = "DELETE FROM tbl_ausleiher WHERE ausleiher_id = ?";
		try (Connection connection = DBConnection.getDC().getConnection();
				PreparedStatement ps = connection.prepareStatement(sql)) {

			ps.setInt(1, id);
			int effekt = ps.executeUpdate();

			return effekt > 0;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}

	}

}
