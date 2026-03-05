package opgave04;

public class Kok extends Thread {
    private Fælles fælles;
    private int id;

    public Kok(Fælles fælles, int id) {
        this.fælles = fælles;
        this.id = id;
    }

    @Override
    public void run() {
        try {
            for (int index = 0; index < 5; index++) {
                fælles.laverBestilling(id);
            }
            Thread.sleep(800);
        } catch (
                InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}

