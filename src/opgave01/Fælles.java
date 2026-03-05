package opgave01;

public class Fælles {
    private int tjenerTæller = 0;
    private int kokTæller = 0;

    public void modtagerBestilling(){
        tjenerTæller++;
    }

    public void laverBestilling(){
        kokTæller++;
    }

    public int getKokTæller() {
        return kokTæller;
    }

    public int getTjenerTæller(){
        return tjenerTæller;
    }
}
