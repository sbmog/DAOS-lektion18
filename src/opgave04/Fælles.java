package opgave04;

public class Fælles {
    private int tjenerTæller = 0;
    private int kokTæller = 0;

    public synchronized void modtagerBestilling(int tjenerId) {
        tjenerTæller++;
        System.out.println("Tjener " + tjenerId + " tager imod bestilling #" + tjenerTæller);
        notifyAll();
    }

    public synchronized void laverBestilling(int kokId) {
        try {
            while (kokTæller >= tjenerTæller) {
                if (kokTæller >= 10) return;
                wait();
            }
            kokTæller++;
            System.out.println("Kok " + kokId + " laver bestilling #" + kokTæller);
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
