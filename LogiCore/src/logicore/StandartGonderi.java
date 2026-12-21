package logicore;

public class StandartGonderi extends Gonderi {
    public StandartGonderi(Stok kaynak, String hedef, int adet, int km) {
        super(kaynak, hedef, adet, km);
    }

    @Override
    public int ucretHesapla() {
        return 30 + 2 * getAdet() + getKm();
    }

    @Override
    public int sureHesapla() {
        // İlk 400 km bir gün sürer. Kalan her 400 km için bir gün eklenir.
        return 1 + (getKm() - 1) / 400;
    }

    @Override
    public String tur() {
        return "Standart";
    }
}
