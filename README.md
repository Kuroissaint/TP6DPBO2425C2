# 🐦 Flappy Bird Java

## Janji

Saya dengan nama Nafis Asyakir Anjar dan Nim 2407915 mengerjakan tugas praktikum 6 dalam mata kuliah Desain dan Pemrograman Berorientasi Objek untuk keberkahan-Nya maka saya tidak akan melakukan kecurangan seperti yang telah di spesifikasikan Aamiin.

---

## 🧩 Desain Program

### Kelas dan Hubungannya

| Kelas | Deskripsi | Atribut Penting | Method Penting |
|-------|------------|-----------------|----------------|
| **App** | Kelas utama yang mengatur tampilan utama (frame) dan pergantian antar panel menggunakan `CardLayout`. | `JFrame frame`, `CardLayout cardLayout`, `JPanel mainPanel`, `Logic logic`, `View view`, `MainMenu menuPanel` | `showMainMenu()`, `showGame()`, `main()` |
| **MainMenu** | Panel menu utama yang berisi tombol untuk memulai atau keluar dari game. | `JButton startButton`, `JButton exitButton` | *Constructor* yang membuat layout dan event tombol |
| **Logic** | Mengatur seluruh logika permainan: pergerakan, gravitasi, tabrakan, dan skor. | `Player player`, `ArrayList<Pipe> pipes`, `Timer gameLoop`, `Timer pipesCooldown`, `int score`, `int highScore`, `boolean gameOver` | `actionPerformed()`, `move()`, `placePipes()`, `increaseScore()`, `restartGame()`, `stopGame()` |
| **View** | Menggambar tampilan permainan (`bird`, `pipes`, teks game over, dll). | `Logic logic`, `int width`, `int height` | `paintComponent()`, `draw()` |
| **Player** | Menyimpan informasi dan perilaku karakter burung. | `int posX`, `int posY`, `int velocityY`, `Image image` | `getBounds()`, `setVelocityY()`, `getVelocityY()` |
| **Pipe** | Representasi objek pipa di permainan. | `int posX`, `int posY`, `int width`, `int height`, `boolean passed`, `Image image` | `getBounds()`, `isPassed()`, `setPassed()` |

---

## 🔄 Alur Program

1. **Program Dimulai melalui (`App.java`)**
   - Membuat `JFrame` utama.
   - Mengatur layout menggunakan `CardLayout` agar bisa berpindah antara **MainMenu** dan **Game Panel**.
   - Menambahkan dua panel:
     - `"Menu"` → dari kelas `MainMenu`
     - `"Game"` → terdiri dari `View` (grafis) dan `Logic` (logika).

2. **Menu Utama (`MainMenu.java`)**
   - Menampilkan panel berisi judul dan dua tombol:
     - **Mulai Game** → memanggil `app.showGame()`
     - **Keluar** → menutup program (`System.exit(0)`).

3. **Masuk ke Game (`Logic.java` + `View.java`)**
   - Game dimulai ketika User menekan **SPASI** :
     - `pipesCooldown` mulai menambah pipa tiap 1,5 detik.
     - `gameLoop` memperbarui posisi player dan pipa setiap frame.
   - Player bisa melompat (SPASI) dan skor bertambah jika melewati pipa.

4. **Game Over & Restart**
   - Ketika player menabrak pipa atau tanah, game berhenti.
   - Tekan **R** untuk restart permainan.
   - Tekan **M** untuk kembali ke menu utama.

5. **Score** & **High Score**
   - Skor ditampilkan di pojok kanan atas
   - Skor tertinggi disimpan selama program berjalan dan ditampilkan di sebelah skor.

---

## ⚙️ Cara Menjalankan Program

1. Pastikan sudah menginstall **JDK 17+**.
2. Buka project di IDE seperti **IntelliJ IDEA** atau **NetBeans**.
3. Jalankan file `App.java`.
4. Tekan:
   - **SPASI** → Mulai & lompat.
   - **R** → Restart game.
   - **M** → Kembali ke menu utama.

---

## 🧠 Catatan Desain

- **CardLayout** digunakan untuk mengatur navigasi antar layar tanpa membuat banyak `JFrame`.
- **Timer Swing** (`javax.swing.Timer`) digunakan untuk membuat animasi dan kontrol waktu.
- Game ini **tidak menyimpan skor tertinggi ke file**, melainkan hanya selama sesi program berjalan.

---

## 🎞 Dokumentasi


https://github.com/user-attachments/assets/2776975d-f9ec-4b10-870c-7f6fb7371b50



