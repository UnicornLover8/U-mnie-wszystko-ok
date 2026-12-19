package game.ui;

import game.Ustawienia;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JProgressBar;
import javax.swing.SwingConstants;
import javax.swing.border.TitledBorder;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Graphics;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.Insets;
import java.awt.image.BufferedImage;

//Ekran walki z potworem

//Do zwobienia: logika walki, bo narazie mam tylko grafikę i to niedokończoną

//Do mnie z przyszłości: przypominajka podziału ekranu, aby potem tego nei szukać, bo wiem, że zapomnę

//CENTER
//  NORTH -> nazwa potwora i jego pasek życia
//  CENTER -> potwór, jego podatności i aktualnie napisy zastępujące logikę ataków, aby sprawdzić czy przyciski sie klikają
//  SOUTH -> pasek energii gracza

//SOUTH
//  CENTER -> przyciski z atakami
//  EAST -> menu i walka od nowa


public class OknoWalki extends JPanel {

    private static final int LICZBA_ATAKOW = 4; //ilość przycisków ataków, jak będę miał czas to moeże zrobi się więcej
    private static final int WYSOKOSC_DOLU = 240; //wysokość ataku i opcji
    private static final int SZEROKOSC_OPCJI = 380;
    private final OknoGry oknoGry; // potrzeba, aby dało się tu przejść z menu
    private final BufferedImage tlo = Ustawienia.wczytajObraz("/grafika/walka_tlo3.png");

    private final JLabel nazwaPotwora = new JLabel("", SwingConstants.CENTER); // napis z nazwą potwora, aktualnie pusty
    private final JProgressBar pasekZyciaPotwora = new JProgressBar(0, 100); // 100 bo tak mam procentowo jeho hpki
    private final JProgressBar pasekEnergii = new JProgressBar(0, 100); // jak wyżej, ale do gracza
    private final JLabel podatnosci = new JLabel("", SwingConstants.CENTER); // podatności potwora
    private final JLabel komunikat = new JLabel("", SwingConstants.CENTER); // ten komunikat który aktualnie zastępuje mi logikę



    public OknoWalki(OknoGry oknoGry) {
        this.oknoGry = oknoGry;

        setLayout(new BorderLayout(10, 10));
        setBackground(Ustawienia.KOLOR_TLA);
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10)); // margines do okoła całości bo mi rzeczy uciekały z ekranu

        add(utworzPolWalki(), BorderLayout.CENTER); // opisane w komentarzu u góry wyjaśniającym strukturę ekranu
        add(utworzDol(), BorderLayout.SOUTH);

        rozpocznijWalke(); // początkowe wartości w walce
    }

    // Ustawia stan początkowy walki
    public void rozpocznijWalke() {
        nazwaPotwora.setText("NAZWA PRZECIWNIKA");
        pasekZyciaPotwora.setValue(100);
        pasekEnergii.setValue(100);
        podatnosci.setText("Znane podatności przeciwnika: [ 1 ]  [ 2 ]");
        komunikat.setText("Wybierz atak"); // placeholder ale w sumie może zostawię bo "w systemach inteligentnych to system ma być inteligentny, nie użytkownik"
    }

    // Pole walki
    private JPanel utworzPolWalki() {
        JPanel arena = new JPanel(new BorderLayout(10, 10));
        arena.setOpaque(false); // obraz tła na cały panel OknoWalki

        //nazwa i pasek życia potwora ---
        JPanel gora = new JPanel();
        gora.setOpaque(false);
        gora.setLayout(new BoxLayout(gora, BoxLayout.Y_AXIS)); //elementy jeden pod drugim

        nazwaPotwora.setFont(Ustawienia.CZCIONKA_PRZYCISKU);
        nazwaPotwora.setForeground(Ustawienia.KOLOR_PRZYCISKOW);
        nazwaPotwora.setAlignmentX(Component.CENTER_ALIGNMENT);

        stylPaska(pasekZyciaPotwora, "Pasek życia potwora", new Color(200, 50, 50), 500);
        pasekZyciaPotwora.setAlignmentX(Component.CENTER_ALIGNMENT);
        pasekZyciaPotwora.setMaximumSize(pasekZyciaPotwora.getPreferredSize()); //ustawienei rozmiaru paska życi apotwora, aby sie nie rozciągnął

        gora.add(nazwaPotwora);
        gora.add(Box.createVerticalStrut(8));
        gora.add(pasekZyciaPotwora);
        arena.add(gora, BorderLayout.NORTH); //pasek życia na górze

        // potwór i jego podatności
        JPanel srodek = new JPanel(new GridBagLayout());
        srodek.setOpaque(false);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.insets = new Insets(8, 8, 8, 8);

        JLabel placeholderPotwora = new JLabel("PRZECIWNIK", SwingConstants.CENTER);
        placeholderPotwora.setFont(Ustawienia.CZCIONKA_TEKSTU);
        placeholderPotwora.setForeground(Ustawienia.KOLOR_PRZYCISKOW);
        placeholderPotwora.setPreferredSize(new Dimension(320, 320)); // zamiast tego kwadratu będą arty przeciwników
        placeholderPotwora.setBorder(BorderFactory.createLineBorder(new Color(220, 40, 40), 4));
        srodek.add(placeholderPotwora, gbc);

        gbc.gridy++;
        podatnosci.setFont(Ustawienia.CZCIONKA_TEKSTU);
        podatnosci.setForeground(Ustawienia.KOLOR_PRZYCISKOW);
        srodek.add(podatnosci, gbc);

        gbc.gridy++;
        komunikat.setFont(Ustawienia.CZCIONKA_WIADOMOSCI_WALKA);
        komunikat.setForeground(Ustawienia.KOLOR_TYTULU);
        srodek.add(komunikat, gbc); //podatności pod potworem

        arena.add(srodek, BorderLayout.CENTER);

        // pasek energii gracza
        JPanel prawoDol = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        prawoDol.setOpaque(false);
        stylPaska(pasekEnergii, "Pasek energii gracza", new Color(150, 200, 30), 320);
        prawoDol.add(pasekEnergii);
        arena.add(prawoDol, BorderLayout.SOUTH);

        return arena;
    }

    // Ataki i  opcje
    private JPanel utworzDol() {
        JPanel dol = new JPanel(new BorderLayout(10, 10));
        dol.setOpaque(false);
        dol.setPreferredSize(new Dimension(0, WYSOKOSC_DOLU)); //szerokość bez znaczenia i tak się rozciąga

        dol.add(utworzPoleAtakow(), BorderLayout.CENTER);
        dol.add(utworzPoleOpcji(), BorderLayout.EAST);
        return dol;
    }

    //narazie całość na dole to placeholder przed dodaniem faktycznych ataków
    private JPanel utworzPoleAtakow() {
        JPanel ataki = new JPanel(new GridLayout(2, 2, 10, 10));
        ataki.setBackground(Ustawienia.TLO_PRZYCISKOW);
        ataki.setBorder(utworzRamkePomocnicza("Ataki i ich efektywności"));

        for (int i = 1; i <= LICZBA_ATAKOW; i++) {
            final int numerAtaku = i; // musi być "final", żeby użyć w lambdzie
            JButton przyciskAtaku = Ustawienia.stworzPrzycisk("Atak " + numerAtaku + "  ", 100, 60);
            przyciskAtaku.addActionListener(e -> komunikat.setText("Wybrano: atak " + numerAtaku + " (logika walki - kolejny etap)"));
            ataki.add(przyciskAtaku);
        }
        return ataki;
    }


    private JPanel utworzPoleOpcji() {
        JPanel opcje = new JPanel(new GridLayout(0, 1, 10, 10));
        opcje.setBackground(Ustawienia.TLO_PRZYCISKOW);
        opcje.setBorder(utworzRamkePomocnicza("Opcje"));
        opcje.setPreferredSize(new Dimension(SZEROKOSC_OPCJI, 0));

        JButton przyciskMenu = Ustawienia.stworzPrzycisk("MENU", 100, 50);
        przyciskMenu.addActionListener(e -> { //potwierdzenie opuszczenia walki
            int popupPotwierdzenia = JOptionPane.showConfirmDialog(this, "Czy na pewno chcesz przerwać walkę i wrócić do menu?", "Przerwanie walki", JOptionPane.YES_NO_OPTION);

            if (popupPotwierdzenia == JOptionPane.YES_OPTION) {
                oknoGry.wyswietlOkno(OknoGry.OKNO_MENU);
            }
        });

        //przywraca walkę do stanu początkowego
        JButton przyciskWalkiOdNowa = Ustawienia.stworzPrzycisk("Zacznij walkę od nowa", 100, 50);
        przyciskWalkiOdNowa.addActionListener(e -> rozpocznijWalke());

        opcje.add(przyciskMenu);
        opcje.add(przyciskWalkiOdNowa);
        return opcje;
    }

    // Pomocnicze
    private TitledBorder utworzRamkePomocnicza(String title) {
        TitledBorder border = BorderFactory.createTitledBorder(BorderFactory.createLineBorder(Ustawienia.KOLOR_PRZYCISKOW, 2), title);
        border.setTitleColor(Ustawienia.KOLOR_PRZYCISKOW);
        border.setTitleFont(Ustawienia.CZCIONKA_TEKSTU);
        return border;
    }

    //styl pasków życia potworka i energii agracza
    private void stylPaska(JProgressBar pasek, String tekst, Color kolor, int szerokosc) {
        pasek.setStringPainted(true);
        pasek.setString(tekst); //napis na pasku
        pasek.setForeground(kolor); //kolor wypełnienia paska
        pasek.setFont(Ustawienia.CZCIONKA_TEKSTU);
        pasek.setPreferredSize(new Dimension(szerokosc, 32));
    }

    @Override // najpierw zostaje zrobione tło, a dopiero potem wczytuje obraz tła
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (tlo != null) {
            g.drawImage(tlo, 0, 0, getWidth(), getHeight(), this); //rysowanie od lewego górnego rogu, rozciąga się na cały ekran
        }
    }
}
