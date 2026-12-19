package game;

import javax.imageio.ImageIO;
import javax.swing.JButton;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.net.URL;


// Ustawienia gry w jednym miejscu, aby była łatwiej ustawiać wszystko wszedzie na raz: stałe: rozmiar, kolory, czcionki i dwie metody pomocnicze: tworzenie przycisku oraz wczytywanie obrazu

public final class Ustawienia {

    private Ustawienia() {

    }

    public static final String TYTUL_GRY = "U mnie wszystko ok";

    // Pole graficzne gry
    public static final int SZEROKOSC_OKNA = 1600;
    public static final int WYSOKOSC_OKNA = 900;

    // Kolory
    public static final Color KOLOR_TLA = new Color(32, 34, 46);
    public static final Color TLO_PRZYCISKOW = new Color(45, 48, 66, 0); //tło przycisków, służyło jako pomoc przy tworzeniu struktury ekranu
    public static final Color KOLOR_PRZYCISKOW = new Color(255, 255, 255); //przyciski
    public static final Color KOLOR_TYTULU = new Color(240, 120, 20, 255); //aktualny kolor tytułu w menu głównym i wiadomości zastępujących funkcjonalność ataku

    // Czcionki
    public static final Font CZCIONKA_TYTULU = new Font("SansSerif", Font.BOLD, 72); //tytuł w menu
    public static final Font CZCIONKA_WIADOMOSCI_WALKA = new Font("SansSerif", Font.ITALIC, 22); //wiadomość zastępująca walkę
    public static final Font CZCIONKA_PRZYCISKU = new Font("SansSerif", Font.BOLD, 24);
    public static final Font CZCIONKA_TEKSTU = new Font("SansSerif", Font.PLAIN, 20);

    // Tworzymy przyciski
    public static JButton stworzPrzycisk(String tekst, int szerokosc, int wysokosc) {
        JButton button = new JButton(tekst);
        button.setFont(CZCIONKA_PRZYCISKU);
        button.setPreferredSize(new Dimension(szerokosc, wysokosc));
        button.setFocusPainted(false); //wyłączenie ramki po kliknięciu
        return button;
    }

    // Wczytuje obraz, jak go nie znajdzie to gra i tak się odpali, ale wyświetli tło w miejscu zgubionego obrazu
    public static BufferedImage wczytajObraz(String sciezkaobrazu) {
        URL url = Ustawienia.class.getResource(sciezkaobrazu);

        if (url == null) {
            System.err.println("Nie znaleziono obrazu: " + sciezkaobrazu);
            return null;
        }

        try {
            return ImageIO.read(url);
        } catch (IOException e) {
            System.err.println("Błąd wczytywania " + sciezkaobrazu + ": " + e.getMessage()); //w razie w wyświetli się opis błędu
            return null;
        }
    }
}