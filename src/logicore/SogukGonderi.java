package logicore;

public class SogukGonderi extends Gonderi {
    public SogukGonderi(Stok kaynak, String hedef, int adet, int km) {
        super(kaynak, hedef, adet, km);
    }

    @Override
    public int ucretHesapla() {
        return 90 + 5 * getAdet() + 2 * getKm();
    }

    @Override
    public int sureHesapla() {
        // İlk 300 km bir gün sürer. Kalan her 300 km için bir gün eklenir.
        return 1 + (getKm() - 1) / 300;
    }

    @Override
    public String tur() {
        return "Soğuk zincir";
    }
}
