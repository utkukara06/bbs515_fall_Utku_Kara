package logicore;

public class EkspresGonderi extends Gonderi {
    public EkspresGonderi(Stok kaynak, String hedef, int adet, int km) {
        super(kaynak, hedef, adet, km);
    }

    @Override
    public int ucretHesapla() {
        return 60 + 3 * getAdet() + 2 * getKm();
    }

    @Override
    public int sureHesapla() {
        // İlk 800 km bir gün sürer. Kalan her 800 km için bir gün eklenir.
        return 1 + (getKm() - 1) / 800;
    }

    @Override
    public String tur() {
        return "Ekspres";
    }
}
