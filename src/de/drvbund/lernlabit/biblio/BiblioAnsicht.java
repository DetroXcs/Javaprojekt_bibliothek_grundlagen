package de.drvbund.lernlabit.biblio;

import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridBagLayout;
import java.awt.ScrollPane;
import java.awt.TextField;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;

public class BiblioAnsicht {

	private JFrame frame;
	private JPanel importPanel;

	private BiblioMitarbeiter mitarbeiter;
	private BiblioNutzer nutzer;

	private DefaultTableModel buchModel;
	private DefaultTableModel nutzerModel;

	private DefaultListModel<Buecher> dmausgeliehen = new DefaultListModel<Buecher>();

	private JTextField bn = new JTextField();
	private JLabel lpw = new JLabel("Passwort: ");
	private JPasswordField pw = new JPasswordField();
	
	private JLabel vnam = new JLabel("Vorname:");
	private JTextField vorna = new JTextField();
	private JLabel nnam = new JLabel("Nachname:");
	private JTextField nachna = new JTextField();
	private JLabel benutzerna = new JLabel("Benutzername:");
	private JTextField bname = new JTextField();
	private JLabel lpass = new JLabel("Passwort:");
	private JPasswordField pass = new JPasswordField();
	
	private BiblioDaten bd = new BiblioDaten();

	private JTable buchTable;
	private JTable nutzerTable;
	private JList<Buecher> jlausgeliehen = new JList<>(dmausgeliehen);


	public BiblioAnsicht() {

	}

	public void erstelleBiblio() {
		
		erstelleMainTabellen();
		frame = new JFrame();
		frame.setTitle("Bibliothek");
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setBounds(0, 0, 1920, 1080); // x y breite höhe

		importPanel = new JPanel(new BorderLayout());
		frame.setContentPane(importPanel);

		panelSwitch(erstelleStartSeite());

		frame.setVisible(true);

	}

	private void updateList() {
		buchModel.setRowCount(0);
		List<Buecher> meineBuecher = bd.gebeAlleBuecher();
		for (Buecher b : meineBuecher) {
			Object[] buchObjekte = { b.getId(), b.getTitel(), b.getAutor(), b.getJahr(),
					String.format("%.2f €", b.getPreis()), b.getAusgeliehen() };
			buchModel.addRow(buchObjekte);
		}
	}

	private void updateNutzer() {
		nutzerModel.setRowCount(0);
		List<BiblioNutzer> alleNutzer = bd.gebealleNutzer();
		for (BiblioNutzer n : alleNutzer) {
			Object[] nutzerObjekte = { n.getAusleiher_id(), n.getVorname(), n.getNachname(), n.getEmail()};
			nutzerModel.addRow(nutzerObjekte);
			
		}
	} 

	private void panelSwitch(JPanel meinPanel) {

		importPanel.removeAll();
		importPanel.add(meinPanel, BorderLayout.CENTER);
		importPanel.revalidate();
		importPanel.repaint();

	}

	private JPanel erstelleStartSeite() {
		JPanel startP = new JPanel();
		startP.setLayout(null);
		startP.setBackground(Color.decode("#EBDECF"));

		JButton btnMit = new JButton("Login Mitarbeiter");
		btnMit.setBounds(860, 300, 200, 50); // x y breite höhe

		btnMit.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {

				panelSwitch(loginMitarbeiter());
				lpw.setText("Passwort");

			}
		});

		JButton btnNut = new JButton("Login Nutzer");
		btnNut.setBounds(860, 400, 200, 50); // x y breite höhe

		btnNut.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {

				panelSwitch(loginNutzer());
				lpw.setText("Nutzer ID");
			}
		});

		startP.add(btnNut);
		startP.add(btnMit);
		return startP;
	}

	private JPanel loginPanel() {
		JPanel loginMP = new JPanel();
		loginMP.setLayout(null);
		loginMP.setBackground(Color.decode("#EBDECF"));

		bn.setBounds(400, 300, 400, 30);// x y breite höhe
		JLabel lbn = new JLabel("Benutzer: ");
		lbn.setBounds(400, 270, 400, 30);
		pw.setBounds(1100, 300, 400, 30);// x y breite höhe
		lpw.setBounds(1100, 270, 400, 30);

		JButton btnback = new JButton("zurück zum Menü");
		btnback.setBounds(1300, 900, 200, 50); // x y breite höhe

		btnback.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				panelSwitch(erstelleStartSeite());
				pw.setText("");
				bn.setText("");
			}
		});

		loginMP.add(btnback);
		loginMP.add(lpw);
		loginMP.add(lbn);
		loginMP.add(pw);
		loginMP.add(bn);
		return loginMP;
	}

	private JPanel erstelleMainPanel() {
		JPanel mainP = new JPanel();
		mainP.setLayout(null);
		mainP.setBackground(Color.decode("#EBDECF"));

		JLabel lliste = new JLabel("Bibliotheks-Katalog");
		lliste.setFont(new Font("Segeo UI", Font.BOLD, 28));
		lliste.setForeground(Color.decode("#2C3E50"));
		lliste.setBounds(100, 50, 400, 40);// x y breite höhe

		JTextField tSuche = new JTextField();
		tSuche.setBorder(BorderFactory.createTitledBorder("Suche nach Titel..."));
		tSuche.setBounds(100, 110, 400, 45);

		tSuche.addKeyListener(new KeyListener() {

			@Override
			public void keyTyped(KeyEvent e) {
				// TODO Auto-generated method stub

			}

			@Override
			public void keyReleased(KeyEvent e) {
				// TODO Auto-generated method stub

			}

			@Override
			public void keyPressed(KeyEvent e) {
				String eingabe = tSuche.getText().trim();
				List<Buecher> gefundeneBuecher = BiblioDaten.findeBuch(eingabe);
				buchModel.setRowCount(0);
				for (Buecher b : gefundeneBuecher) {
					Object[] buchObjekte = { b.getId(), b.getTitel(), b.getAutor(), b.getJahr(),
							String.format("%.2f €", b.getPreis()), b.getAusgeliehen() };
					buchModel.addRow(buchObjekte);
				}

			}
		});
		
		JScrollPane scrollPane = new JScrollPane(buchTable);
		scrollPane.setBounds(100, 180, 800, 750); // x y breite höhe
		scrollPane.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY));
		updateList();

		JButton btnLoeschen = new JButton("Eintrag löschen");
		btnLoeschen.setBounds(1400, 500, 200, 50);
		btnLoeschen.setVisible(mitarbeiter != null);

		btnLoeschen.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				int indexBuch = buchTable.getSelectedRow();
				int indexNutzer = nutzerTable.getSelectedRow();
				
				if (indexBuch != -1) {
					int id = (int) buchTable.getValueAt(indexBuch, 0);
					if (bd.buchLoeschen(id)) {
						updateList();
					}
				} else if (indexNutzer != -1) {
					int nutzerID = (int) nutzerTable.getValueAt(indexNutzer, 0);
					if (bd.nutzerLoeschen(nutzerID)) {
						updateNutzer();
					}
				} else {
					JOptionPane.showMessageDialog(frame, "Wähle einen Eintag aus");
				}
			}
		});

		JButton btnback = new JButton("Abmelden");
		btnback.setBounds(1400, 900, 200, 50); // x y breite höhe

		btnback.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				panelSwitch(erstelleStartSeite());
				nutzer = null;
				mitarbeiter = null;

			}
		});

		JButton btnerstellen = new JButton("Seite der Erstellungen");
		btnerstellen.setBounds(1400, 400, 200, 50);
		btnerstellen.setVisible(mitarbeiter != null);
		btnerstellen.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				panelSwitch(erstelleBuchMitPanel());

			}
		});

		mainP.add(tSuche);
		mainP.add(lliste);
		mainP.add(btnLoeschen);
		mainP.add(scrollPane);
		mainP.add(btnback);
		mainP.add(btnerstellen);
		return mainP;
	}

	private JPanel erstelleBuchMitPanel() {
		JPanel erstelleP = new JPanel();
		erstelleP.setLayout(null);
		erstelleP.setBackground(Color.decode("#EBDECF"));

		JButton btnback = new JButton("zurück");
		btnback.setBounds(1400, 900, 200, 50); // x y breite höhe
		btnback.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				panelSwitch(mainPanelMitarbeiter());

			}
		});

		JLabel tueber = new JLabel("Titel:");
		tueber.setBounds(200, 200, 200, 30);
		JTextField titel = new JTextField();
		titel.setBounds(240, 200, 300, 30); // x y breite höhe

		JLabel tautor = new JLabel("Autor:");
		tautor.setBounds(200, 300, 200, 30);
		JTextField autor = new JTextField();
		autor.setBounds(240, 300, 300, 30);

		JLabel tpreis = new JLabel("Preis:");
		tpreis.setBounds(200, 400, 200, 30);
		JTextField preis = new JTextField();
		preis.setBounds(240, 400, 300, 30);

		JLabel tjahr = new JLabel("Jahr:");
		tjahr.setBounds(200, 500, 200, 30);
		JTextField jahr = new JTextField();
		jahr.setBounds(240, 500, 300, 30);

		JButton btnbucherstellen = new JButton("Buch speichern");
		btnbucherstellen.setBounds(240, 600, 200, 50); // x y breite höhe

		btnbucherstellen.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				String atitel = titel.getText().trim();
				String aautor = autor.getText().trim();
				String apreis = preis.getText().trim();
				String ajahr = jahr.getText().trim();

				if (atitel.isEmpty() || aautor.isEmpty()) {
					JOptionPane.showMessageDialog(frame, "Titel und Autor sind Pflichtfelder");
					return;
				}

				BuecherBuilder builder = new BuecherBuilder(atitel, aautor);

				if (!apreis.isEmpty()) {
					try {
						double p = Double.parseDouble(apreis);
						builder.withPreis(p);
					} catch (NumberFormatException ex) {
						JOptionPane.showMessageDialog(frame, "kein gültiger Preis");
						return;
					}

				}

				if (!ajahr.isEmpty()) {
					try {
						int j = Integer.parseInt(ajahr);
						builder.withJahr(j);
					} catch (NumberFormatException ex) {
						JOptionPane.showMessageDialog(frame, "Jahr ist nicht gültig");
						return;
					}
				}

				Buecher buch = builder.build();
				if (BiblioDaten.buchAnlegen(buch)) {
					JOptionPane.showMessageDialog(frame, "Buch erstellt");
					updateList();
					titel.setText("");
					autor.setText("");
					preis.setText("");
					jahr.setText("");
				}

			}
		});

		JLabel tvorname = new JLabel("Vorname:");
		tvorname.setBounds(600, 200, 200, 30);
		JTextField vorname = new JTextField();
		vorname.setBounds(680, 200, 300, 30); // x y breite höhe

		JLabel tnachname = new JLabel("Nachname:");
		tnachname.setBounds(600, 300, 200, 30);
		JTextField nachname = new JTextField();
		nachname.setBounds(680, 300, 300, 30);

		JLabel temail = new JLabel("E-mail:");
		temail.setBounds(600, 400, 200, 30);
		JTextField email = new JTextField();
		email.setBounds(680, 400, 300, 30);

		JButton btnerstelleNutzer = new JButton("Nutzer speichern");
		btnerstelleNutzer.setBounds(680, 600, 200, 50);
		btnerstelleNutzer.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				String vor = vorname.getText().trim();
				String nach = nachname.getText().trim();
				String mail = email.getText().trim();

				if (vor.isEmpty() || nach.isEmpty()) {
					JOptionPane.showMessageDialog(frame, "Vor- und Nachname sind Pflichtfelder");
					return;
				}
				NutzerBuilder nutzer = new NutzerBuilder(vor, nach);
				if (!mail.isEmpty()) {
					nutzer.withMail(mail);
				}
				BiblioNutzer nutzerr = nutzer.build();
				if (bd.nutzerAnlegen(nutzerr)) {
					JOptionPane.showMessageDialog(frame, "Nutzer wurde angelegt");
					updateNutzer();
					tvorname.setText("");
					tnachname.setText("");
					temail.setText("");
				}

			}
		});
		

		
		vnam.setBounds(1000, 200, 200, 30);
	    vorna.setBounds(1080, 200, 300, 30);
	    
	    nnam.setBounds(1000, 300, 200, 30);
	    nachna.setBounds(1080, 300, 300, 30);
	    
	    benutzerna.setBounds(1000, 400, 200, 30);
	    bname.setBounds(1080, 400, 300, 30);
	    
	    lpass.setBounds(1000, 500, 200, 30);
	    pass.setBounds(1080, 500, 300, 30);
		
		vnam.setVisible(false);
		vorna.setVisible(false);
		nnam.setVisible(false);
		nachna.setVisible(false);
		benutzerna.setVisible(false);
		bname.setVisible(false);
		lpass.setVisible(false);
		pass.setVisible(false);
		
		
		if( 5 == mitarbeiter.getId()) {
			vnam.setVisible(true);
			vorna.setVisible(true);
			nnam.setVisible(true);
			nachna.setVisible(true);
			benutzerna.setVisible(true);
			bname.setVisible(true);
			lpass.setVisible(true);
			pass.setVisible(true);
		}
	    
	    JButton btnMiterstellen =  new JButton("Mitarbeiter erstellen");
	    btnMiterstellen.setBounds(1080, 600, 200, 50);
	    
	    btnMiterstellen.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				String v = vorna.getText().trim();
				String n = nachna.getText().trim();
				String b = bname.getText().trim();
				String p = pass.getText().trim();
				
				if(v.isEmpty() || n.isEmpty() || b.isEmpty() || p.isEmpty()) {
					JOptionPane.showMessageDialog(frame, "Alle Felder sind Pflichtfelder");
					return;
				}
				BiblioMitarbeiter mit = new BiblioMitarbeiter(v, n, p, b);
				if (bd.mitarbeiterAnlegen(mit)) {
					JOptionPane.showMessageDialog(frame, "Es wurde ein neuer Mitarbeiter erstellt");
					vorna.setText("");
					nachna.setText("");
					bname.setText("");
					pass.setText("");
				}else {
					JOptionPane.showMessageDialog(frame, "Fehler: Mitarbeiter konnte nicht gespeichert werden.");
				}
			}
		});

		erstelleP.add(btnMiterstellen);
		erstelleP.add(vnam);
		erstelleP.add(vorna);
		erstelleP.add(nnam);
		erstelleP.add(nachna);
		erstelleP.add(benutzerna);
		erstelleP.add(bname);
		erstelleP.add(lpass);
		erstelleP.add(pass);
		erstelleP.add(btnerstelleNutzer);
		erstelleP.add(tvorname);
		erstelleP.add(vorname);
		erstelleP.add(tnachname);
		erstelleP.add(nachname);
		erstelleP.add(temail);
		erstelleP.add(email);
		erstelleP.add(btnbucherstellen);
		erstelleP.add(tjahr);
		erstelleP.add(jahr);
		erstelleP.add(tpreis);
		erstelleP.add(preis);
		erstelleP.add(autor);
		erstelleP.add(tautor);
		erstelleP.add(tueber);
		erstelleP.add(titel);
		erstelleP.add(btnback);

		return erstelleP;
	}

	private JButton gebeMitConfirmbtn() {
		JButton bestaetigenMit = new JButton("Anmelden");
		bestaetigenMit.setBounds(750, 550, 400, 60);

		bestaetigenMit.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {

				String benutzer = bn.getText().trim();
				String passwort = pw.getText().trim();

				mitarbeiter = BiblioDaten.istPasswort(benutzer, passwort);

				if (mitarbeiter != null) {
					JOptionPane.showMessageDialog(frame, "Willkommen: " + mitarbeiter.getBenutzername());
					panelSwitch(mainPanelMitarbeiter());
				} else {
					JOptionPane.showMessageDialog(frame, "Benutzer oder Passwort stimmt nicht");
				}
				bn.setText("");
				pw.setText("");
			}
		});

		return bestaetigenMit;
	}

	private JButton gebeNutzerConfirmbtn() {
		JButton bestaetigenMit = new JButton("Anmelden");
		bestaetigenMit.setBounds(750, 550, 400, 60);

		bestaetigenMit.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {

				String benutzer = bn.getText().trim();
				String passwort = pw.getText().trim();

				try {
					int p = Integer.parseInt(passwort);

					nutzer = BiblioDaten.istPasswortNutzer(benutzer, p);

					if (nutzer != null) {
						JOptionPane.showMessageDialog(frame, "Willkommen: " + nutzer.getVorname());
						panelSwitch(mainPanelNutzer());
					} else {
						JOptionPane.showMessageDialog(frame, "Benutzer oder ID stimmt nicht");
					}
				} catch (NumberFormatException ex) {
					JOptionPane.showMessageDialog(frame, "Die Nutzer ID muss eine Zahl sein!");
				}
				bn.setText("");
				pw.setText("");
			}
		});

		return bestaetigenMit;
	}

	private JPanel loginMitarbeiter() {
		JPanel mitP = loginPanel();
		mitP.add(gebeMitConfirmbtn());

		return mitP;
	}

	private JPanel loginNutzer() {
		JPanel nutzerP = loginPanel();
		nutzerP.add(gebeNutzerConfirmbtn());
		return nutzerP;
	}

	private JPanel mainPanelNutzer() {
		JPanel nutzerP = erstelleMainPanel();
		nutzerP.add(ausleihButton());
		nutzerP.add(meinAusleihlistbtn());
		return nutzerP;
	}

	private JPanel mainPanelMitarbeiter() {
		JPanel mitP = erstelleMainPanel();
		updateNutzer();
		JScrollPane scrollPaneM = new JScrollPane(nutzerTable);
		scrollPaneM.setBounds(920, 180, 450, 750); // x y breite höhe
		mitP.add(scrollPaneM);
		return mitP;

	}

	private JButton ausleihButton() {

		JButton ausleihenbtn = new JButton("Ausleihen");

		ausleihenbtn.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {

				int index = buchTable.getSelectedRow();

				if (index != -1) {
					
					Object status = buchTable.getValueAt(5, index);
					if (status.equals(1)) {
						JOptionPane.showMessageDialog(frame, "Dieses Buch ist bereits ausgeliehen");
						return;
					}
					int buchID = (int) buchTable.getValueAt(index, 0);
					if(bd.buchAusleihen(buchID, nutzer.getAusleiher_id())) {
						updateList();
					}
				} 

			}
		});
		ausleihenbtn.setBounds(1400, 800, 200, 50);
		return ausleihenbtn;

	}

	private JButton meinAusleihlistbtn() {
		JButton seiteAusgeliehenbtn = new JButton("meine Bücher");

		seiteAusgeliehenbtn.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				meineBliste();
				panelSwitch(panelAusgeliehen());

			}
		});

		seiteAusgeliehenbtn.setBounds(1400, 700, 200, 50);

		return seiteAusgeliehenbtn;
	}

	private JButton backNutzermainPanelbtn() {
		JButton back = new JButton("zurück");
		back.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				panelSwitch(mainPanelNutzer());

			}
		});
		back.setBounds(1400, 900, 200, 50);
		return back;
	}

	private JPanel panelAusgeliehen() {
		JPanel ausleihP = new JPanel();
		ausleihP.setLayout(null);
		ausleihP.setBackground(Color.decode("#EBDECF"));
		ausleihP.add(backNutzermainPanelbtn());
		JScrollPane sp = new JScrollPane(jlausgeliehen);
		sp.setBounds(100, 200, 800, 750);
		ausleihP.add(buchZurueckgebenbtn());
		ausleihP.add(sp);
		JLabel lliste = new JLabel("Meine ausgeliehenen Bücher");
		lliste.setFont(new Font("Serif", Font.BOLD, 24)); // Art Form Größe
		lliste.setBounds(100, 160, 300, 30);// x y breite höhe
		ausleihP.add(lliste);
		return ausleihP;
	}

	private void meineBliste() {
		dmausgeliehen.clear();
		List<Buecher> ausgeliehen = bd.meineAusgeliehenenBuecher(nutzer.getAusleiher_id());
		if (ausgeliehen != null) {
			for (Buecher b : ausgeliehen) {
				dmausgeliehen.addElement(b);
			}
		}
	}

	private JButton buchZurueckgebenbtn() {
		JButton zurueck = new JButton("Buch zurückgeben");
		zurueck.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				int index = jlausgeliehen.getSelectedIndex();
				if (index != -1) {
					Buecher b = dmausgeliehen.getElementAt(index);
					if (bd.buchZurueck(b.getId())) {
						meineBliste();

					}
				} else {
					JOptionPane.showMessageDialog(frame, "Wähle ein Buch aus, welches du zurückbringen möchtest");
				}
			}
		});

		zurueck.setBounds(1400, 800, 200, 50);
		return zurueck;
	}

	private void erstelleMainTabellen() {
		String[] buchSpalten = { "ID", "Titel", "Autor", "Jahr", "Preis", "Status" };
		buchModel = new DefaultTableModel(buchSpalten, 0) {
			@Override
			public boolean isCellEditable(int row, int column) {
				return false;
			}
		};
		buchTable = new JTable(buchModel);
		buchTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
		buchTable.setRowHeight(30);
		buchTable.setShowVerticalLines(false);
		buchTable.setGridColor(Color.lightGray);
		buchTable.getColumnModel().getColumn(0).setPreferredWidth(40); 
		buchTable.getColumnModel().getColumn(1).setPreferredWidth(350);
		buchTable.getColumnModel().getColumn(2).setPreferredWidth(200);
		buchTable.getColumnModel().getColumn(3).setPreferredWidth(60);
		buchTable.getColumnModel().getColumn(4).setPreferredWidth(80);
		buchTable.getColumnModel().getColumn(5).setPreferredWidth(40);
		buchTable.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

		String[] nutzerSpalten = { "ID", "Vorname", "Nachname", "E-Mail" };
		nutzerModel = new DefaultTableModel(nutzerSpalten, 0) {
			@Override
			public boolean isCellEditable(int row, int column) {
				return false;
			}
		};
		nutzerTable = new JTable(nutzerModel);
		nutzerTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
		nutzerTable.setRowHeight(30);
		nutzerTable.setShowVerticalLines(false);
		nutzerTable.getColumnModel().getColumn(0).setPreferredWidth(40);
		nutzerTable.getColumnModel().getColumn(1).setPreferredWidth(120);
		nutzerTable.getColumnModel().getColumn(2).setPreferredWidth(120);
		nutzerTable.getColumnModel().getColumn(3).setPreferredWidth(300);
		buchTable.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
	}

}
