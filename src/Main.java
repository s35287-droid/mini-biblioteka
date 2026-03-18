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
    }

}
