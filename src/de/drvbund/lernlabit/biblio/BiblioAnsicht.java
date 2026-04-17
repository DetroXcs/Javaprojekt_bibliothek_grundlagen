package de.drvbund.lernlabit.biblio;

import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;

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
import java.util.List;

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

	private DefaultListModel<Buecher> dm = new DefaultListModel<>();
	private DefaultListModel<BiblioNutzer> dmN = new DefaultListModel<>();
	private DefaultListModel<Buecher> dmausgeliehen = new DefaultListModel<Buecher>();

	private JTextField bn = new JTextField();
	private JLabel lpw = new JLabel("Passwort: ");
	private JPasswordField pw = new JPasswordField();

	private BiblioDaten bd = new BiblioDaten();

	private JList<Buecher> meineBuecherliste = new JList<>(dm);
	private JList<BiblioNutzer> meineNutzer = new JList<>(dmN);
	private JList<Buecher> jlausgeliehen = new JList<>(dmausgeliehen);

	public BiblioAnsicht() {

	}

	public void erstelleBiblio() {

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
		dm.clear();
		List<Buecher> meineBuecher = bd.gebeAlleBuecher();
		for (Buecher b : meineBuecher) {
			dm.addElement(b);
		}
	}

	private void updateNutzer() {
		dmN.clear();

		List<BiblioNutzer> alleNutzer = bd.gebealleNutzer();

		for (BiblioNutzer n : alleNutzer) {
			dmN.addElement(n);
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

		JButton btnLoeschen = new JButton("lösche Eintrag");
		btnLoeschen.setBounds(1300, 500, 200, 50);
		btnLoeschen.setVisible(mitarbeiter != null);

		btnLoeschen.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				int index = meineBuecherliste.getSelectedIndex();
				if (index != -1) {
					Buecher b = dm.getElementAt(index);
					if (BiblioDaten.buchLoeschen(b.getId())) {
						updateList();
					}
				} else {
					JOptionPane.showMessageDialog(frame, "Bitte Buch wählen!");
				}
			}
		});

		JButton btnback = new JButton("Abmelden");
		btnback.setBounds(1300, 900, 200, 50); // x y breite höhe

		btnback.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				panelSwitch(erstelleStartSeite());
				nutzer = null;
				mitarbeiter = null;

			}
		});

		JButton btnerstellen = new JButton("Buch erstellen");
		btnerstellen.setBounds(1300, 400, 200, 50);
		btnerstellen.setVisible(mitarbeiter != null);
		btnerstellen.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				panelSwitch(erstelleBuchPanel());

			}
		});

		JLabel lliste = new JLabel("Bücherliste");
		lliste.setFont(new Font("Serif", Font.BOLD, 24)); // Art Form Größe
		lliste.setBounds(100, 100, 200, 30);// x y breite höhe

		JTextField tSuche = new JTextField();
		tSuche.setBounds(100, 150, 400, 30);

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
				dm.clear();
				for (Buecher buch : gefundeneBuecher) {
					dm.addElement(buch);
				}

			}
		});

		meineBuecherliste.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
		JScrollPane scrollPane = new JScrollPane(meineBuecherliste);
		scrollPane.setBounds(100, 200, 800, 750); // x y breite höhe
		updateList();

		mainP.add(tSuche);
		mainP.add(lliste);
		mainP.add(btnLoeschen);
		mainP.add(scrollPane);
		mainP.add(btnback);
		mainP.add(btnerstellen);
		return mainP;
	}

	private JPanel erstelleBuchPanel() {
		JPanel erstelleP = new JPanel();
		erstelleP.setLayout(null);
		erstelleP.setBackground(Color.decode("#EBDECF"));

		JButton btnback = new JButton("zurück");
		btnback.setBounds(1300, 900, 200, 50); // x y breite höhe
		btnback.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				panelSwitch(erstelleMainPanel());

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

		JButton btnerstellen = new JButton("Buch speichern");
		btnerstellen.setBounds(100, 50, 200, 50); // x y breite höhe

		btnerstellen.addActionListener(new ActionListener() {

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

		erstelleP.add(btnerstellen);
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
		JScrollPane scrollPane = new JScrollPane(meineNutzer);
		scrollPane.setBounds(920, 200, 350, 750); // x y breite höhe
		mitP.add(scrollPane);
		return mitP;
	}

	private JButton ausleihButton() {

		JButton ausleihenbtn = new JButton("Ausleihen");

		ausleihenbtn.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {

				int index = meineBuecherliste.getSelectedIndex();

				if (index != -1) {
					Buecher b = dm.getElementAt(index);
					if(b.getAusgeliehen() == 1 || b.getAusleiher_id() > 0) {
						JOptionPane.showMessageDialog(frame, "Dieses Buch ist bereits ausgeliehen");
						return;
					}
					if (BiblioDaten.buchAusleihen(b.getId(), nutzer.getAusleiher_id())) {
						updateList();
					}
					else {
						JOptionPane.showMessageDialog(frame, "Es konnte kein Buch ausgeliehen werden");
					}
				}

			}
		});
		ausleihenbtn.setBounds(1300, 800, 200, 50);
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

		seiteAusgeliehenbtn.setBounds(1300, 700, 200, 50);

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
		back.setBounds(1300, 900, 200, 50);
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
		JButton zurueck =  new JButton("Buch zurückgeben");
		zurueck.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				int index = jlausgeliehen.getSelectedIndex();
				if(index != -1) {
						Buecher b = dmausgeliehen.getElementAt(index);
						if(bd.buchZurueck(b.getId())) {
							meineBliste();

				}
				}else {
					JOptionPane.showMessageDialog(frame, "Wähle ein Buch aus, welches du zurückbringen möchtest");
				}
			}
		});
		
		zurueck.setBounds(1300, 800, 200, 50);
		return zurueck;
	}

}
