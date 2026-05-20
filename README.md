# MovieApp - Panduan Setup

## Struktur Project
```
MovieApp/
├── src/
│   ├── model/
│   │   ├── FilmInterface.java    (Interface CRUD)
│   │   ├── BaseDAO.java          (Abstract class - Inheritance)
│   │   ├── Film.java             (Model - Encapsulation)
│   │   └── FilmDAO.java          (DAO - implements Interface, extends BaseDAO)
│   ├── controller/
│   │   └── FilmController.java   (MVC Controller)
│   ├── view/
│   │   └── FilmView.java         (MVC View - GUI Swing)
│   └── database/
│       └── DBConnection.java     (Koneksi JDBC)
├── lib/
│   └── mysql-connector-j-8.0.33.jar  ← HARUS DIDOWNLOAD MANUAL
└── nbproject/
```

## Langkah Setup

### 1. Import Database
- Buka phpMyAdmin atau MySQL Workbench
- Import file `movie_db_(1).txt` (SQL dump yang sudah tersedia)
- Pastikan database `movie_db` sudah terbuat dengan tabel `film`

### 2. Download MySQL Connector
- Download dari: https://dev.mysql.com/downloads/connector/j/
  (pilih "Platform Independent" → .zip)
- Ekstrak dan ambil file `mysql-connector-j-8.0.33.jar`
- Letakkan di folder `lib/` dalam project ini

### 3. Buka di NetBeans
- Buka NetBeans IDE
- File → Open Project → pilih folder `MovieApp`
- Klik kanan project → Properties → Libraries
  - Pastikan `mysql-connector-j-8.0.33.jar` sudah ada di Compile tab
  - Jika belum: klik "Add JAR/Folder" → pilih `lib/mysql-connector-j-8.0.33.jar`

### 4. Sesuaikan Koneksi Database
Edit file `src/database/DBConnection.java`:
```java
private static final String URL = "jdbc:mysql://localhost:3306/movie_db";
private static final String USER = "root";    // sesuaikan username MySQL
private static final String PASSWORD = "";    // sesuaikan password MySQL
```

### 5. Jalankan Program
- Klik kanan project → Run
- Atau tekan F6

## Konsep OOP yang Diterapkan
- **Interface**: `FilmInterface` mendefinisikan kontrak CRUD (tambah, getAll, update, delete)
- **Inheritance**: `FilmDAO` extends `BaseDAO` untuk mendapatkan method `getConnection()`
- **Encapsulation**: `Film` menggunakan private fields dengan getter/setter

## Pola MVC
- **Model**: `Film`, `FilmDAO`, `BaseDAO`, `FilmInterface`
- **View**: `FilmView` (tampilan GUI Swing)
- **Controller**: `FilmController` (jembatan View ↔ Model)
