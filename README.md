# Latihan GUI Java (Swing) - Form Biodata Mahasiswa

**NIM :** F1D02510003
**Nama :** Arni Kumara Dewi

## Deskripsi

Aplikasi sederhana untuk menginput NIM, Nama, dan Email, lalu menampilkannya pada area data tersimpan. Dibuat menggunakan Java Swing sebagai latihan GUI.

## Komponen Utama GUI yang Digunakan

### 1. Top-Level Container

| Class | Fungsi |
|-------|--------|
| `JFrame` | Jendela utama aplikasi. Semua komponen lain ditempatkan di dalamnya. |

### 2. Intermediate Container

| Class | Fungsi |
|-------|--------|
| `JPanel` | Mengelompokkan komponen (panel judul, panel form, panel tombol). |
| `JScrollPane` | Membungkus `JTextArea` agar dapat di-scroll. |

### 3. Atomic Component

| Class | Fungsi |
|-------|--------|
| `JLabel` | Menampilkan teks judul dan label field. |
| `JTextField` | Input NIM, Nama, dan Email. |
| `JButton` | Tombol Simpan dan Reset. |
| `JTextArea` | Menampilkan data yang sudah disimpan. |

### 4. Layout Classes

| Class | Dipakai pada |
|-------|--------------|
| `BorderLayout` | Susunan utama `JFrame` (judul di utara, form di tengah, hasil di selatan). |
| `GridLayout` | Panel form (3 baris x 2 kolom: label dan input). |
| `FlowLayout` | Panel judul dan panel tombol. |

### 5. Event Listener

| Class / Interface | Method yang di-override | Fungsi |
|-------------------|-------------------------|--------|
| `ActionListener` (interface) | `actionPerformed()` | Aksi saat tombol Simpan / Reset diklik. Class `FormBiodata` meng-implement interface ini, lalu tombol didaftarkan dengan `addActionListener(this)`. |

## Screenshot

### Tampilan Awal
![Tampilan Awal](tampilan_awal.png)

### Setelah Simpan Data
![Setelah Simpan Data](setelah_simpan.png)

## Cara Menjalankan

```bash
javac FormBiodata.java
java FormBiodata
```

Membutuhkan JDK 8 atau lebih baru.
