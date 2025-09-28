public class Personel {
    private static final int GUNLUK_UCRET = 2000;
    private static final int PRIM_LIMIT_1 = 20;
    private static final int PRIM_MIKTAR_1 = 1000; // 20 günden fazla her gün için
    private static final int PRIM_LIMIT_2 = 25;
    private static final int PRIM_MIKTAR_2 = 3000; // 25 günden fazla her gün için


    private String ad;
    private String soyad;
    private int calisilanGun;
    private double maas;
    private double prim;


    public Personel(String ad, String soyad, int calisilanGun) {
        this.ad = ad;
        this.soyad = soyad;
        this.calisilanGun = calisilanGun;
        this.maas = 0;
        this.prim = 0;
    }



    /**
     * Personelin çalıştığı gün sayısına göre maaşını ve primini hesaplar.
     */
    public void hesaplaMaasVePrim() {
        // Prim hesaplamayı çağır
        this.prim = hesaplaPrim();


        double temelMaas = (double) this.calisilanGun * GUNLUK_UCRET;

        // Toplam Maaş = Temel Maaş + Prim
        this.maas = temelMaas + this.prim;
    }

    /**
     * Çalışılan gün sayısına göre prim miktarını hesaplar.
     * @return Toplam prim miktarı
     */
    private double hesaplaPrim() {

        double toplamPrim = 0;


        if (this.calisilanGun > PRIM_LIMIT_1) {
            int fazlaGun1 = this.calisilanGun - PRIM_LIMIT_1;
            toplamPrim += (double) fazlaGun1 * PRIM_MIKTAR_1;
        }


        if (this.calisilanGun > PRIM_LIMIT_2) {
            int fazlaGun2 = this.calisilanGun - PRIM_LIMIT_2;
            toplamPrim += (double) fazlaGun2 * PRIM_MIKTAR_2;
        }

        return toplamPrim;
    }



    @Override
    public String toString() {

        String maasDurumu = (maas > 0)
                ? String.format("%,.2f TL", maas)
                : "Henüz Hesaplanmadı";

        String primDurumu = (prim > 0)
                ? String.format("%,.2f TL", prim)
                : "Henüz Hesaplanmadı";

        double temelMaas = (double) this.calisilanGun * GUNLUK_UCRET;

        return "\n*** Personel Maaş Detayı ***" +
                "\nAdı Soyadı: " + ad + " " + soyad +
                "\nÇalışılan Gün: " + calisilanGun + " gün" +
                "\nGünlük Ücret: " + String.format("%,.2f TL", (double) GUNLUK_UCRET) +
                "\nTemel Maaş: " + String.format("%,.2f TL", temelMaas) +
                "\nToplam Prim: " + primDurumu +
                "\n---" +
                "\nNET MAAŞ: " + maasDurumu;
    }
}

