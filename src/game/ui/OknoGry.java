package game.ui;
//203827
import game.Ustawienia;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import java.awt.CardLayout;
import java.awt.Dimension;

 //Główne okno gry
 //CardLayout - w danej chwili widać dokładnie jedną z kart czyli w tym przypadku ekranów

//DO ZROBIENIA:
//Naprawić błąd: kliknięcie ataku przesuwa placeholder potwora
//sprawdzenie czy kod nadal działa
//Klasy: atak, potwór, walka z logiką gry
//sprawdzenie czy kod nadal działa
//utworzenie grafik potworów i wszystkich innych, gdzie aktualnie są placeholdery
//sprawdzenie, czy kod nadal działa
//kilka potworów pod rząd, odblokowywanie nowych umiejętności
//sprawdzenie, czy kod nadal działa
//ekran samouczka, wyjaśniający mechaniki
//sprawdzenie, czy kod nadal działa


public class OknoGry extends JFrame {

    //nazwy kart, jest ich tyle, ile ekranów, aktualnie 2
    public static final String OKNO_MENU = "MENU";
    public static final String OKNO_WALKI = "WALKA";

    private final CardLayout cardLayout = new CardLayout();
    private final JPanel cardsPanel = new JPanel(cardLayout);

    //ekrany gry
    private final MenuGlowne menuGlowne;
    private final OknoWalki oknoWalki;

    public OknoGry() {
        super(Ustawienia.TYTUL_GRY);
        setDefaultCloseOperation(EXIT_ON_CLOSE); // program się zamknie x i nie będzie ukrywał się w tle

        menuGlowne = new MenuGlowne(this);
        oknoWalki = new OknoWalki(this);

        // Nazwa karty, po których je wywołamy
        cardsPanel.add(menuGlowne, OKNO_MENU);
        cardsPanel.add(oknoWalki, OKNO_WALKI);

        // Ustawienie wielkości okna
        cardsPanel.setPreferredSize(new Dimension(Ustawienia.SZEROKOSC_OKNA, Ustawienia.WYSOKOSC_OKNA));
        setContentPane(cardsPanel);

        setResizable(false);         // stały rozmiar okna
        pack();                      // rozmiar okna zależy od zawartości
        setLocationRelativeTo(null); // wyśrodkuj

        cardLayout.show(cardsPanel, OKNO_MENU);
    }

    public void wyswietlOkno(String screenName) {
        if (OKNO_WALKI.equals(screenName)) {
            oknoWalki.rozpocznijWalke(); // każde wejście = nowa walka
        }
        cardLayout.show(cardsPanel, screenName);
    }

    // odpala program, zacząłem mając więcej klas, po zrobieniu porządków najwięcej sensu miało wrzucić maina tutaj,
    // bo założenie "zrobię sobie klasę na absolutnie wszystko" zrobło mi śmietnik z kodu i się zacząłem gubić
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new OknoGry().setVisible(true));
    }
}