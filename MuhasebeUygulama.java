public class MuhasebeUygulama {
    public static void main(String[] args) {


        Personel p1 = new Personel("Ali", "Yılmaz", 20);
        p1.hesaplaMaasVePrim();
        System.out.println("--- Örnek 1: Prim Sınırında (20 gün) ---");
        System.out.println(p1);



        Personel p2 = new Personel("Ayşe", "Demir", 22);
        p2.hesaplaMaasVePrim();
        System.out.println("\n--- Örnek 2: Birinci Prim Sınırını Geçen (22 gün) ---");
        System.out.println(p2);


        Personel p3 = new Personel("Mehmet", "Kaya", 27);
        p3.hesaplaMaasVePrim();
        System.out.println("\n--- Örnek 3: İkinci Prim Sınırını Geçen (27 gün) ---");
        System.out.println(p3);
    }
}
