package logicore;

import java.util.Scanner;

public class Giris {
    private static Scanner klavye = new Scanner(System.in);

    public static String metin(String soru) {
        System.out.print(soru);
        String cevap = klavye.nextLine().trim();
        if (cevap.length() == 0) {
            throw new IllegalArgumentException("Bu alan boş bırakılamaz.");
        }
        return cevap;
    }

    public static int sayi(String soru) {
        int cevap = Integer.parseInt(metin(soru));
        if (cevap < 0 || cevap > 1000000) {
            throw new IllegalArgumentException("0 ile 1000000 arasında bir sayı girin.");
        }
        return cevap;
    }
}
