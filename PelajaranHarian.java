public class PelajaranHarian {
   
    public static void main(String[] args) {
        String[] MataPelajaran = {"Matematika", "Bahasa Indonesia", "IPA", "IPS", "Bahasa Inggris"};

        System.out.println("Daftar Mata Pelajaran:");
        for (int i = 0; i < MataPelajaran.length; i++) {
            System.out.println((i + 1) + ". " + MataPelajaran[i]);
        }
    }
}