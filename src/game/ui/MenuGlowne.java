package game.ui;

import game.Ustawienia;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import java.awt.Graphics;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.image.BufferedImage;


//Menu tytułowe

public class MenuGlowne extends JPanel {

    private final BufferedImage tlo = Ustawienia.wczytajObraz("/grafika/menu_tlo.jpg");

    public MenuGlowne(OknoGry oknoGry) {
        setLayout(new GridBagLayout());
        setBackground(Ustawienia.KOLOR_TLA); //kolor gdy obraz się weźmie i nie wczyta

        GridBagConstraints gbc = new GridBagConstraints(); //w której części siatki mają znaleźć się elementy
        gbc.gridx = 0;
        gbc.gridy = 0;

        // Tytuł, zapisany WIELKIMI literami, wyśrodkowany
        gbc.insets = new Insets(10, 10, 60, 10); //większy margines na dole tytułu gry
        JLabel tytul = new JLabel(Ustawienia.TYTUL_GRY.toUpperCase(), SwingConstants.CENTER);
        tytul.setFont(Ustawienia.CZCIONKA_TYTULU);
        tytul.setForeground(Ustawienia.KOLOR_TYTULU);
        add(tytul, gbc);
        gbc.insets = new Insets(10, 10, 10, 10); //powrót do zwykłego marginesu

        // Przyciski
        JButton przyciskStartu = Ustawienia.stworzPrzycisk("Rozpocznij walkę", 360, 64);
        przyciskStartu.addActionListener(e -> oknoGry.wyswietlOkno(OknoGry.OKNO_WALKI));
        gbc.gridy++; //przejście do kolejnego elementu siatki przy tworzeniu przycisku
        add(przyciskStartu, gbc);

        JButton przyciskSamouczka = Ustawienia.stworzPrzycisk("Samouczek", 360, 64);
        przyciskSamouczka.addActionListener(e -> JOptionPane.showMessageDialog(this, "Tutaj pojawi się samouczek sterowania", "Samouczek", JOptionPane.INFORMATION_MESSAGE)); //placeholder, zostanei podmieniony na planszę samouczka, gdy zostanie ona zrobiona
        gbc.gridy++;
        add(przyciskSamouczka, gbc);

        JButton przyciskWyjscia = Ustawienia.stworzPrzycisk("Wyjdź z gry", 360, 64);
        przyciskWyjscia.addActionListener(e -> System.exit(0));
        gbc.gridy++;
        add(przyciskWyjscia, gbc);
    }

    @Override // najpierw zostaje zrobione tło, a dopiero potem wczytuje obraz tła
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (tlo != null) {
            g.drawImage(tlo, 0, 0, getWidth(), getHeight(), this); //rysowanie od lewego górnego rogu, rozciąga się na cały ekran
        }
    }
}