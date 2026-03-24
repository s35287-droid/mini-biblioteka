public class Biblioteka {
    private książka[] ksiazki;
    private int liczbaKsiazek;

    public Biblioteka(int pojemnosc) {
        ksiazki = new książka[pojemnosc];
        liczbaKsiazek = 0;
    }

    public void dodajKsiazke(książka ksiazka) {
        if (liczbaKsiazek < ksiazki.length) {
            ksiazki[liczbaKsiazek] = ksiazka;
            liczbaKsiazek++;
        }
    }

    public void wypiszDostepneKsiazki() {
        for (int i = 0; i < liczbaKsiazek; i++) {
            if (ksiazki[i].dostępna()) {
                ksiazki[i].wypiszInfo();
            }
        }
    }

    public książka znajdzKsiazkePoTytule(String tytul) {
        for (int i = 0; i < liczbaKsiazek; i++) {
            if (ksiazki[i].tytuł().equals(tytul)) {
                return ksiazki[i];
            }
        }
        return null;
    }

    public int policzDostepneKsiazki() {
        int suma = 0;
        for (int i = 0; i < liczbaKsiazek; i++) {
            if (ksiazki[i].dostępna()) {
                suma++;
            }
        }
        return suma;
    }
}
