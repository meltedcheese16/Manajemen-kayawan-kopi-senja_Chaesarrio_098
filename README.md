# Manajemen-kayawan-kopi-senja
Nama  : Chaesarrio Taufikul Hakim

NIM   : 2409116096

Dosen Pengampu  : Muhammad Fawaz Saputra, S.T., M.Eng

## Penjelasan Singkat
Sistem dirancang untuk menghitung total gaji pegawai di UMKM Kopi Senja, baik pegawai tetap maupun pegawai magang.
Setiap jenis pegawai memiliki cara perhitungan gaji yang berbeda, tetapi diatur dalam satu struktur program yang efisien menggunakan prinsip Encapsulation, Inheritance, dan Polymorphism.

## Encapsulation (Enkapsulasi)
Encapsulation digunakan untuk menjaga keamanan data pegawai, seperti nama dan ID, agar tidak dapat diakses atau diubah secara langsung dari luar kelas.
Semua atribut disembunyikan (private) dan hanya bisa diakses melalui getter dan setter.

Penerapan Private :

<img width="394" height="121" alt="image" src="https://github.com/user-attachments/assets/4e0d519f-715e-465d-94bf-3438af0067dc" />


<img width="640" height="89" alt="image" src="https://github.com/user-attachments/assets/05f486f6-e4ea-4520-a53b-79e0bb64cd08" />


<img width="638" height="82" alt="image" src="https://github.com/user-attachments/assets/e7edb3f4-c8da-4ab1-9aae-b1864cd44374" />

Penerapan Method getter setter :

<img width="822" height="547" alt="image" src="https://github.com/user-attachments/assets/95519f09-1dc6-4a9d-8a5f-6a379b7b370f" />


## Inheritance (Pewarisan)
Konsep Inheritance diterapkan dengan membuat class PegawaiTetap dan PegawaiMagang sebagai turunan (subclass) dari class Pegawai.
Dengan cara ini, kedua jenis pegawai otomatis memiliki atribut dasar (nama, idPegawai, jabatan) tanpa perlu menulis ulang.

Class Induk :

<img width="1092" height="673" alt="image" src="https://github.com/user-attachments/assets/8b59bbc6-ac23-487b-9f54-c445642b924f" />

Class Perwarisan :

<img width="1495" height="431" alt="image" src="https://github.com/user-attachments/assets/40b737ae-2ecf-46dc-9ec0-6fa8768c79db" />

<img width="1419" height="564" alt="image" src="https://github.com/user-attachments/assets/0a36a4f9-5ff0-4d0f-b1d1-bcdf4c2d9fa3" />

## Polymorphism (Banyak Bentuk)
Polymorphism memungkinkan method yang sama (hitungGaji()) menghasilkan hasil yang berbeda tergantung jenis objek yang memanggilnya.
Dengan satu struktur daftar (ArrayList<Pegawai>), sistem bisa menghitung gaji semua jenis pegawai tanpa harus memisahkan logika.

<img width="1191" height="502" alt="image" src="https://github.com/user-attachments/assets/1548ab52-a54a-48e2-b908-a5d91ff02cf9" />

<pre>Penjelasan:
Semua objek (PegawaiTetap & PegawaiMagang) disimpan dalam satu list bertipe Pegawai.
Saat hitungGaji() dipanggil, Java akan otomatis menjalankan versi yang sesuai dengan jenis objeknya.
Ini menunjukkan Polymorphism dinamis (runtime polymorphism).</pre>

## Output


<img width="887" height="405" alt="image" src="https://github.com/user-attachments/assets/34d6024f-b96f-4e53-bd38-adfcf1fe8c2a" />


<pre>Penjelasan Output :
Program menampilkan daftar seluruh karyawan yang disimpan di ArrayList.
Untuk setiap karyawan, sistem menampilkan nama, tipe karyawan, dan total gaji.
Terjadi polymorphism karena setiap objek memanggil versi hitungGaji() yang berbeda meskipun menggunakan referensi tipe Karyawan.
Total gaji berbeda sesuai jenis dan rumus masing-masing karyawan.</pre>






