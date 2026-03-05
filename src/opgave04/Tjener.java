package opgave03;

public class Tjener extends Thread {
    private Fælles fælles;
    private int id;

    public Tjener(Fælles fælles, int id) {
        this.fælles = fælles;
        this.id = id;
    }

    @Override
    public void run() {
        try {
            for (int index = 0; index < 5; index++) {
                synchronized (fælles) {
                    fælles.tjenerTæller++;
                    System.out.println("Tjener " + id + " tager imod bestilling #" + fælles.tjenerTæller);
                    fælles.notify();
                }
                Thread.sleep(500);
            }
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
