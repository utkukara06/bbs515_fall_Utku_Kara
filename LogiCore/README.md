# LogiCore

BBS515 Nesne Yönelimli Programlama dersi için Java ile geliştirilen konsol uygulaması. Birden fazla depoda ürün stoklarını izler, gönderi ücretini ve teslimat süresini hesaplar.

[Proje raporu](Rapor.pdf) · [Java kaynak kodları](src/logicore) · [Başlangıç sınıfı](src/logicore/Main.java)

## Eclipse ile çalıştırma

1. Depoyu **Code → Download ZIP** ile indirip arşivi açın.
2. Eclipse’te **File → Import → General → Existing Projects into Workspace** yolunu izleyin.
3. **Select root directory** alanında `.project` dosyasını içeren klasörü seçin. LogiCore projesini işaretleyip **Finish** düğmesine basın.
4. `src/logicore/Main.java` dosyasını **Run As → Java Application** ile çalıştırın. Girişleri Console sekmesinde yapın.

Harici kütüphane gerekmez. Kodlama UTF-8’dir. Uygulama kayıtları bellekte tutar. Menüde 0 seçildiğinde oturum kapanır ve kayıtlar silinir.

## Örnek işlem

1. **1** ile Ankara deposuna 10 adet Süt ekleyin. Alt sınırı 3 olarak girin.
2. **6** ile 1 numaralı stoktan 7 adet seçin. Hedef olarak İzmir, mesafe olarak 450 km ve tür olarak 3 (soğuk zincir) girin.
3. Önizlemede ücret 1.025 TL, tahmini süre 2 gündür. **E** ile onaylandığında stok 3 adede iner ve uyarı çıkar. **H** ile iptal edilirse stok değişmez.
4. **8** ile gönderi durumunu ilerletin. **9** ile kalan stoku, gönderi sayısını ve toplam ücreti kontrol edin.

## Sınıflar

| Sınıf | Görev |
| --- | --- |
| Main ve Giris | Menü, kullanıcı girdileri ve hata yönetimi |
| Stok ve StokYonetimi | Depo ve ürün bazında kayıt, arama, güncelleme, silme ve eşik kontrolü |
| Gonderi | Ortak gönderi bilgileri ve durum geçişleri |
| StandartGonderi, EkspresGonderi ve SogukGonderi | Taşıma türüne göre ücret ve süre hesabı |
| GonderiYonetimi | Gönderi onayı, stoktan düşme, takip ve özet |

Mesafeyi kullanıcı girer. Tarifeler simülasyon amaçlıdır.
