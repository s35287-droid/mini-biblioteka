public class książka {
    private String tytuł;
    private String autor;
    private int liczbaStron;
    private boolean dostępna;

    public książka(String tytuł, String autor, int liczbaStron, boolean dostępna) {
        this.tytuł = tytuł;
        this.autor = autor;
        this.liczbaStron = liczbaStron;
        this.dostępna = dostępna;
    }

    public void wypiszInfo() {
        System.out.println("Tytuł: " + this.tytuł);
        System.out.println("Autor: " + this.autor);
        System.out.println("Liczba stron: " + this.liczbaStron);
        System.out.println("Dostępna: " + this.dostępna);

    }

    public void wypożycz() {
        if (dostępna) {
            dostępna = false;
            System.out.println("Książka dostępna " + tytuł);

        } else {
            System.out.print("Książka niedostępna" + tytuł);
        }
    }

    public void zwróć() {
        if (dostępna) {
            dostępna = true;
            System.out.println("Zwrócono ksiażkę " + tytuł);

        } else {
            System.out.println("Nie zwrócono książki " + tytuł);
        }
    }
}
