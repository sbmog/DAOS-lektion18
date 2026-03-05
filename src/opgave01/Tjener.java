package opgave01;

public class Tjener extends Thread{
    private Fælles fælles;
    private int id;

    public Tjener(Fælles fælles, int id) {
        this.fælles = fælles;
        this.id = id;
    }

    @Override
    public void run(){
        for (int index = 0; index < 5; index++) {
            fælles.modtagerBestilling();
            System.out.println("Tjener " + id + " tager imod bestilling #" + fælles.getTjenerTæller());
        }
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
