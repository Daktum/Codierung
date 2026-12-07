import java.util.ArrayList;

public class KfzInhalt {
    public String zeichenkombi;
    public ArrayList<Integer> zahlen;

    public KfzInhalt(String zeichenkombi, int... zahlen) {
        this.zeichenkombi = zeichenkombi;
        this.zahlen = new ArrayList<Integer>();
        for (int z : zahlen) {
            this.zahlen.add(z);   // aufsteigend sortiert übergeben
        }
    }
}