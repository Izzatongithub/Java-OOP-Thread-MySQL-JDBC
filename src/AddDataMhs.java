import java.sql.Connection;
import java.sql.PreparedStatement;

public class AddDataMhs implements Runnable {
    
    private String nama;
    private String nim;
    private String program_studi;

    public AddDataMhs(String nama, String nim, String program_studi) {
        this.nama = nama;
        this.nim = nim;
        this.program_studi = program_studi;
    }

    @Override
    public void run() {
        try (Connection conn = Config.getConnection()) {
            String sql = "INSERT INTO mahasiswa (nama, nim, program_studi) VALUES (?, ?, ?)";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, nama);
            stmt.setString(2, nim);
            stmt.setString(3, program_studi);
            stmt.executeUpdate();

            System.out.println("[" + Thread.currentThread().getName() + "] Data '" + nama + "' berhasil disimpan!");
        } catch (Exception e) {
            System.out.println("[" + Thread.currentThread().getName() + "] Error: " + e.getMessage());
        }
    }

}
