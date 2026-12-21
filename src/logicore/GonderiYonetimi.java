package logicore;

import java.util.ArrayList;

public class GonderiYonetimi {
    private ArrayList<Gonderi> gonderiler = new ArrayList<Gonderi>();

    public void gonder(Stok s) {
        int adet = Giris.sayi("Gönderilecek adet: ");
        if (adet == 0 || adet > s.getAdet()) {
            System.out.println("Adet sıfırdan büyük olmalı ve stok miktarını aşmamalı.");
            return;
        }
        String hedef = Giris.metin("Teslimat adresi: ");
        int km = Giris.sayi("Mesafe (km): ");
        int tip = Giris.sayi("1 Standart, 2 Ekspres, 3 Soğuk zincir: ");
        Gonderi yeni;
        if (tip == 1) {
            yeni = new StandartGonderi(s, hedef, adet, km);
        } else if (tip == 2) {
            yeni = new EkspresGonderi(s, hedef, adet, km);
        } else if (tip == 3) {
            yeni = new SogukGonderi(s, hedef, adet, km);
        } else {
            System.out.println("Geçersiz gönderi türü.");
            return;
        }

        // Stok yalnızca onaydan sonra azalır.
        yeni.yazdir();
        if (!Giris.metin("Gönderi onaylansın mı? (E/H): ").equalsIgnoreCase("E")) {
            System.out.println("Gönderi iptal edildi.");
            return;
        }
        gonderiler.add(yeni);
        s.setAdet(s.getAdet() - adet);
        System.out.println("Gönderi oluşturuldu. No: " + gonderiler.size());
        s.yazdir();
    }

    public void listele() {
        if (gonderiler.size() == 0) {
            System.out.println("Henüz gönderi yok.");
        }
        for (int i = 0; i < gonderiler.size(); i++) {
            System.out.print((i + 1) + ". ");
            gonderiler.get(i).yazdir();
        }
    }

    public void durumGuncelle() {
        listele();
        if (gonderiler.size() == 0) {
            return;
        }
        int no = Giris.sayi("Gönderi no: ");
        if (no < 1 || no > gonderiler.size()) {
            System.out.println("Geçersiz gönderi numarası.");
            return;
        }
        Gonderi g = gonderiler.get(no - 1);
        g.ilerlet();
        g.yazdir();
    }

    public void ozet(long stok) {
        long toplam = 0;
        for (int i = 0; i < gonderiler.size(); i++) {
            toplam = toplam + gonderiler.get(i).ucretHesapla();
        }
        System.out.println("Toplam stok: " + stok + " adet");
        System.out.println("Gönderi sayısı: " + gonderiler.size());
        System.out.println("Toplam taşıma ücreti: " + toplam + " TL");
    }
}
