package nyopgave02;

import java.util.concurrent.Semaphore;

public class Fælles {
    public int tjenerTæller = 0;
    public int kokTæller = 0;

    public final Semaphore tjenerSemaphore = new Semaphore(0);
    public final Semaphore kokSemaphore = new Semaphore(1);


}
