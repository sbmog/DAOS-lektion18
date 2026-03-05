package opgave03;

public class Kok extends Thread {
    private Fælles fælles;

    public Kok(Fælles fælles) {
        this.fælles = fælles;
    }

    @Override
    public void run() {
        try {
            for (int index = 0; index < 10; index++) {
                fælles.laverBestilling();
            }
            Thread.sleep(800);
        } catch (
                InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}

