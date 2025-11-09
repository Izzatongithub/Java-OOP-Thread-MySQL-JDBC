// import java.sql.Connection;
// import java.sql.ResultSet;

import java.sql.*;


public class ViewDataMhs implements Runnable {

    @Override
    public void run() {
        try (Connection conn = Config.getConnection()) {
            System.out.println("[" + Thread.currentThread().getName() + "] Terhubung ke database!");

            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM mahasiswa");

            System.out.println("");
            System.out.println("=== Data Mahasiswa ===");

            //loop untuk menampilkan semua data yang diambil
            while (rs.next()) {
                System.out.println("[" + Thread.currentThread().getName() + "] "
                        + rs.getInt("id") + " | "
                        + rs.getString("nama") + " | "
                        + rs.getString("nim") + " | "
                        + rs.getString("program_studi"));

                //jeda antar data        
                Thread.sleep(400);
            }

            System.out.println("[" + Thread.currentThread().getName() + "] Selesai memuat data mahasiswa!");
        } catch (Exception e) {
            System.out.println("[" + Thread.currentThread().getName() + "] Error: " + e.getMessage());
        }
    }

}
