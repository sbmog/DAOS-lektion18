package opgave01;

public class Kok extends Thread {
    private Fælles fælles;

    public Kok(Fælles fælles) {
        this.fælles = fælles;
    }

    @Override
    public void run() {
        for (int index = 0; index < 10; index++) {
            if (fælles.getKokTæller() <= fælles.getTjenerTæller()) {
                fælles.laverBestilling();
                System.out.println("Kokken laver bestilling #" + fælles.getKokTæller());
            }else {
                System.out.println("Kokken venter på bestilling...");
            }
            try {
                Thread.sleep(1200);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
