package logicore;

import java.util.ArrayList;

public class StokYonetimi {
    private ArrayList<Stok> stoklar = new ArrayList<Stok>();

    public void ekle() {
        String depo = Giris.metin("Depo: ");
        String urun = Giris.metin("Ürün: ");
        for (int i = 0; i < stoklar.size(); i++) {
            Stok s = stoklar.get(i);
            if (s.getDepo().equalsIgnoreCase(depo) && s.getUrun().equalsIgnoreCase(urun)) {
                System.out.println("Bu ürün depoda kayıtlı. Stok güncellemeyi kullanın.");
                return;
            }
        }
        int adet = Giris.sayi("Adet: ");
        int sinir = Giris.sayi("Alt sınır: ");
        Stok yeni = new Stok(depo, urun, adet, sinir);
        stoklar.add(yeni);
        System.out.println("Stok eklendi.");
        yeni.yazdir();
    }

    public void listele(String urun) {
        boolean bulundu = false;
        for (int i = 0; i < stoklar.size(); i++) {
            Stok s = stoklar.get(i);
            if (urun.equals("") || s.getUrun().equalsIgnoreCase(urun)) {
                System.out.print((i + 1) + ". ");
                s.yazdir();
                bulundu = true;
            }
        }
        if (!bulundu) {
            System.out.println("Kayıt bulunamadı.");
        }
    }

    public Stok stokSec() {
        listele("");
        if (stoklar.size() == 0) {
            throw new IllegalArgumentException("Önce stok ekleyin.");
        }
        int no = Giris.sayi("Stok sıra no: ");
        if (no < 1 || no > stoklar.size()) {
            throw new IllegalArgumentException("Geçersiz stok numarası.");
        }
        return stoklar.get(no - 1);
    }

    public void guncelle() {
        Stok s = stokSec();
        s.setAdet(Giris.sayi("Yeni toplam adet: "));
        System.out.println("Stok güncellendi.");
        s.yazdir();
    }

    public void sil() {
        Stok s = stokSec();
        if (Giris.metin("Silinsin mi? (E/H): ").equalsIgnoreCase("E")) {
            stoklar.remove(s);
            System.out.println("Stok silindi.");
        } else {
            System.out.println("Silme iptal edildi.");
        }
    }

    public long toplamAdet() {
        long stok = 0;
        for (int i = 0; i < stoklar.size(); i++) {
            stok = stok + stoklar.get(i).getAdet();
        }
        return stok;
    }
}
