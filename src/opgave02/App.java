package nyopgave02;

public class App {
    public static void main(String[] args) {
        Fælles fælles = new Fælles();

        Tjener tjener1 = new Tjener(fælles, 1);
        Tjener tjener2 = new Tjener(fælles, 2);
        Kok kok = new Kok(fælles);

        tjener1.start();
        tjener2.start();
        kok.start();

        try {
            tjener1.join();
            tjener2.join();
            kok.join();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        System.out.println("Alle bestillinger håndteret.");
    }
}
