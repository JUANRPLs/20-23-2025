public class HewanPeliharaan {
    public static void main(String[] args) {
        String[] hewan = {"Kucing", "Anjing", "Ikan", "Kelinci", "Burung", "Hamster"};
        System.out.println("Hewan peliharaan dengan nama lebih dari 4 huruf:");
        for (int i = 0; i < hewan.length; i++) {
            if (hewan[i].length() >5){
                System.out.println(hewan[i]);
            }
        }
    }
}
