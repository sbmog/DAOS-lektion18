package opgave02;

import java.util.concurrent.Semaphore;

public class Fælles {
    private int tjenerTæller = 0;
    private int kokTæller = 0;

    public final Semaphore tjenerSemaphore = new Semaphore(1);
    public final Semaphore kokSemaphore = new Semaphore(0);

    public void modtagerBestilling(int tjenerId){
        try {
            tjenerSemaphore.acquire();
            tjenerTæller++;
            System.out.println("Tjener " + tjenerId + " tager imod bestilling #" + tjenerTæller);
            tjenerSemaphore.release();
            kokSemaphore.release();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    public void laverBestilling(){
        try {
            kokSemaphore.acquire();
            kokTæller++;
            System.out.println("Kokken laver bestilling #" + kokTæller);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    public int getKokTæller() {
        return kokTæller;
    }

    public int getTjenerTæller(){
        return tjenerTæller;
    }
}
