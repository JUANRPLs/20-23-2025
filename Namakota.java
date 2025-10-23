public class Namakota {
    public static void main(String[] args) {
        String[] kota = {"Jakarta", "Bandung", "Surabaya", "Medan", "Semarang", "Makassar","Yogyakarta", "Palembang"};
        System.out.println("Kota dengan nama lebih dari 6 huruf:");
        for (int i = 0; i < kota.length; i++) {
            if (kota[i].length() > 6) {
                System.out.println(kota[i]);
            }
        }
    }
}