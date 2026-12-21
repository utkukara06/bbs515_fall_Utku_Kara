package logicore;

public class Main {
    public static void main(String[] args) {
        StokYonetimi stoklar = new StokYonetimi();
        GonderiYonetimi gonderiler = new GonderiYonetimi();

        while (true) {
            System.out.println("\n--- LogiCore ---");
            System.out.println("1 Stok ekle    2 Listele    3 Ürün ara    4 Stok güncelle");
            System.out.println("5 Stok sil     6 Gönder     7 Gönderiler  8 Durum ilerlet");
            System.out.println("9 Özet         0 Çıkış");
            try {
                int secim = Giris.sayi("Seçim: ");
                switch (secim) {
                    case 1: stoklar.ekle(); break;
                    case 2: stoklar.listele(""); break;
                    case 3: stoklar.listele(Giris.metin("Ürün adı: ")); break;
                    case 4: stoklar.guncelle(); break;
                    case 5: stoklar.sil(); break;
                    case 6: gonderiler.gonder(stoklar.stokSec()); break;
                    case 7: gonderiler.listele(); break;
                    case 8: gonderiler.durumGuncelle(); break;
                    case 9: gonderiler.ozet(stoklar.toplamAdet()); break;
                    case 0: return;
                    default: System.out.println("Menüden bir sayı seçin.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Lütfen bir tam sayı girin.");
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            } catch (java.util.NoSuchElementException e) {
                return;
            }
        }
    }
}
