package nyopgave02;

public class Kok extends Thread {
    private Fælles fælles;

    public Kok(Fælles fælles) {
        this.fælles = fælles;
    }

    @Override
    public void run() {
        try {
            for (int index = 0; index < 10; index++) {
                fælles.tjenerSemaphore.acquire();
                fælles.kokTæller++;
                System.out.println("Kokken laver bestilling #" + fælles.kokTæller);
                Thread.sleep(800);
                fælles.kokSemaphore.release();
            }
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

    }
}
