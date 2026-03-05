package opgave04;

public class App {
    public static void main(String[] args) {
        Fælles fælles = new Fælles();

        Tjener tjener1 = new Tjener(fælles, 1);
        Tjener tjener2 = new Tjener(fælles, 2);
        Kok kok1 = new Kok(fælles, 1);
        Kok kok2 = new Kok(fælles, 2);

        tjener1.start();
        tjener2.start();
        kok1.start();
        kok2.start();

        try {
            tjener1.join();
            tjener2.join();
            kok1.join();
            kok2.join();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        System.out.println("Alle bestillinger håndteret.");
    }
}
