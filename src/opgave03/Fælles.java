package opgave03;

public class Fælles {
    private int tjenerTæller = 0;
    private int kokTæller = 0;

    public synchronized void modtagerBestilling(int tjenerId) {
        tjenerTæller++;
        System.out.println("Tjener " + tjenerId + " tager imod bestilling #" + tjenerTæller);
        notify();
    }

    public synchronized void laverBestilling() {
        try {
            while (kokTæller >= tjenerTæller) {
                wait();
            }
            kokTæller++;
            System.out.println("Kokken laver bestilling #" + kokTæller);

        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    public int getKokTæller() {
        return kokTæller;
    }

    public int getTjenerTæller() {
        return tjenerTæller;
    }
}
