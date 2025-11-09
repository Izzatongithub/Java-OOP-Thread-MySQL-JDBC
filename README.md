## Contoh penggunaan Thread dan MySQL JDBC



## Struktur Folder

<img width="201" height="302" alt="image" src="https://github.com/user-attachments/assets/82b09ea6-8763-4cbb-a351-1f333e1c668a" />

## Penjelasan tiap class

1. `Config.java` 
    Class ini mengatur koneksi ke database MySQL menggunakan JDBC. 
    
    <img width="318" height="138" alt="image" src="https://github.com/user-attachments/assets/f5e8dba0-2582-42b3-874d-6476a7113971" />
    
    Jika berhasil terhubung, koneksi akan dikembalikan; jika gagal, program akan mencetak pesan “Koneksi gagal”.

2. `AddDataMhs.java`
    Class ini bertugas menambahkan data mahasiswa baru ke database.
    Setiap objek baru yang dibuat pada `AddDataMhs` akan dijalankan oleh satu thread yang berbeda.

    contoh output:
   
    <img width="241" height="83" alt="image" src="https://github.com/user-attachments/assets/6901bd81-1149-4373-a50b-2c119ed322ca" />

3. `ViewDataMhs.java`
   Class ini menampilkan seluruh data mahasiswa dari tabel `mahasiswa`.
   Proses pembacaan dilakukan dalam thread terpisah, dengan delay kecil `(Thread.sleep(400))` agar simulasi paralel lebih jelas terlihat.

   contoh output:

   <img width="251" height="187" alt="image" src="https://github.com/user-attachments/assets/2f2dd8ca-a17f-48aa-b5b4-c0e877fa0966" />

4. `Main.java`
   Class utama yang mengatur urutan eksekusi thread yaitu Membuat 5 thread untuk menambahkan data mahasiswa baru, Menunggu semua proses penambahan selesai `(join())`, Menjalankan 1 thread untuk     membaca dan menampilkan semua data.

   Contoh output program lengkap:
   
   <img width="540" height="359" alt="image" src="https://github.com/user-attachments/assets/51a9ff0d-41e9-4287-84fb-974a8efe6f25" />

## Struktur Database

  <img width="510" height="230" alt="image" src="https://github.com/user-attachments/assets/90fff6ef-7fce-4f64-b841-4594147a8eae" />


