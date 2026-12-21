package logicore;

public abstract class Gonderi {
    private Stok kaynak;
    private String hedef;
    private int adet;
    private int km;
    private String durum = "Hazırlanıyor";

    public Gonderi(Stok kaynak, String hedef, int adet, int km) {
        if (adet <= 0 || km <= 0) {
            throw new IllegalArgumentException("Adet ve mesafe pozitif olmalı.");
        }
        this.kaynak = kaynak;
        this.hedef = hedef;
        this.adet = adet;
        this.km = km;
    }

    public int getAdet() {
        return adet;
    }

    public int getKm() {
        return km;
    }

    public abstract int ucretHesapla();
    public abstract int sureHesapla();
    public abstract String tur();

    public void ilerlet() {
        if (durum.equals("Hazırlanıyor")) {
            durum = "Yolda";
        } else if (durum.equals("Yolda")) {
            durum = "Teslim edildi";
        } else {
            System.out.println("Bu gönderi zaten teslim edildi.");
        }
    }

    public void yazdir() {
        System.out.println(kaynak.getDepo() + " -> " + hedef + " | " + kaynak.getUrun()
                + " x " + adet + " | " + km + " km");
        System.out.println(tur() + " | " + ucretHesapla() + " TL | Tahmin: "
                + sureHesapla() + " gün | " + durum);
    }
}
