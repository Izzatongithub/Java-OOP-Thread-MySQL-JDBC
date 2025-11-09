public class Main {
    public static void main(String[] args) throws Exception {
        
        // System.out.println("=== Data Mahasiswa ===");
        System.out.println("");

        //objek thread
        Thread loadThread = new Thread(new ViewDataMhs(), " ");
        Thread addThread1 = new Thread(new AddDataMhs("Nufa", "F1D02310052", "Teknik Komputer"), "tambah-1");
        Thread addThread2 = new Thread(new AddDataMhs("Fadila", "F1D02310048", "Sains Data"), "tambah-2");
        Thread addThread3 = new Thread(new AddDataMhs("Bayu", "F1D02310144", "Informatika"), "tambah-3");
        Thread addThread4 = new Thread(new AddDataMhs("Ifad", "F1D02310096", "Informatika"), "tambah-4");
        Thread addThread5 = new Thread(new AddDataMhs("Izzat", "F1D02310114", "Informatika"), "tambah-5");

        //menjalankan thread
        addThread1.start();
        addThread2.start();
        addThread3.start();
        addThread4.start();
        addThread5.start();
        
        loadThread.start();
        
        try {

            //digunakan untuk menunggu thread skrng dijalankan sebelum ke thread selanjutnya
            addThread1.join();
            addThread2.join();
            addThread3.join();
            addThread4.join();
            addThread5.join();
            
            loadThread.join();

        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("\n=== Semua proses selesai ===");
    }

}
