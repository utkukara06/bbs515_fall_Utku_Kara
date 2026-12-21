package logicore;

public class Stok {
    private String depo;
    private String urun;
    private int adet;
    private int altSinir;

    public Stok(String depo, String urun, int adet, int altSinir) {
        this.depo = depo;
        this.urun = urun;
        setAdet(adet);
        if (altSinir < 0) {
            throw new IllegalArgumentException("Alt sınır negatif olamaz.");
        }
        this.altSinir = altSinir;
    }

    public String getDepo() {
        return depo;
    }

    public String getUrun() {
        return urun;
    }

    public int getAdet() {
        return adet;
    }

    public void setAdet(int adet) {
        if (adet < 0) {
            throw new IllegalArgumentException("Stok negatif olamaz.");
        }
        this.adet = adet;
    }

    public void yazdir() {
        System.out.println(depo + " | " + urun + " | Stok: " + adet + " | Alt sınır: " + altSinir);
        if (adet <= altSinir) {
            System.out.println("Uyarı: " + urun + " için stok takviyesi gerekiyor.");
        }
    }
}
