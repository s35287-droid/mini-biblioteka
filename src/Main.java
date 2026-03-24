//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        książka harryPotter = new książka("Harry Potter", "J.K. Rowling", 300, true);
        harryPotter.wypiszInfo();
        harryPotter.wypożycz();
        harryPotter.zwróć();

        książka lalka = new książka("Lalka", "Stanisław Wyspiański", 500, true);
        lalka.wypiszInfo();
        lalka.wypożycz();
        lalka.zwróć();

        książka Dziady = new książka("Dziady", "Stanisław Wyspiański", 700, false);
        Dziady.wypiszInfo();
        Dziady.wypożycz();
        Dziady.zwróć();


        czytelnik czytelnik1 = new czytelnik("Jan", "Kowalski", 1001);
        czytelnik czytelnik2 = new czytelnik("Anna", "Nowak", 1002);

        System.out.println("--- Stan początkowy ---");
        czytelnik1.wypiszDane();
        czytelnik2.wypiszDane();

        System.out.println("\n--- Po kilku wypożyczeniach ---");
        czytelnik1.zwiekszLiczbeWypozyczen();
        czytelnik1.zwiekszLiczbeWypozyczen();
        czytelnik2.zwiekszLiczbeWypozyczen();
        czytelnik1.wypiszDane();
        czytelnik2.wypiszDane();

        System.out.println("\n--- Po zwrotach ---");
        czytelnik1.zmniejszLiczbeWypozyczen();

        czytelnik1.wypiszDane();
    }

}
