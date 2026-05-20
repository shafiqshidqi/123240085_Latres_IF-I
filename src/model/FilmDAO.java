package model;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class FilmDAO extends BaseDAO implements FilmInterface {

    @Override
    public void tambah(Film film) {
        String sql = "INSERT INTO film (judul, alur, penokohan, akting, nilai) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, film.getJudul());
            ps.setFloat(2, film.getAlur());
            ps.setFloat(3, film.getPenokohan());
            ps.setFloat(4, film.getAkting());
            ps.setFloat(5, film.getNilai());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Gagal menambah data: " + e.getMessage());
        }
    }

    @Override
    public List<Film> getAll() {
        List<Film> list = new ArrayList<>();
        String sql = "SELECT * FROM film";
        try (Connection conn = getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                Film f = new Film();
                f.setIdFilm(rs.getInt("id_film"));
                f.setJudul(rs.getString("judul"));
                f.setAlur(rs.getFloat("alur"));
                f.setPenokohan(rs.getFloat("penokohan"));
                f.setAkting(rs.getFloat("akting"));
                f.setNilai(rs.getFloat("nilai"));
                list.add(f);
            }
        } catch (SQLException e) {
            throw new RuntimeException("Gagal mengambil data: " + e.getMessage());
        }
        return list;
    }

    @Override
    public void update(Film film) {
        String sql = "UPDATE film SET judul=?, alur=?, penokohan=?, akting=?, nilai=? WHERE id_film=?";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, film.getJudul());
            ps.setFloat(2, film.getAlur());
            ps.setFloat(3, film.getPenokohan());
            ps.setFloat(4, film.getAkting());
            ps.setFloat(5, film.getNilai());
            ps.setInt(6, film.getIdFilm());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Gagal mengupdate data: " + e.getMessage());
        }
    }

    @Override
    public void delete(int idFilm) {
        String sql = "DELETE FROM film WHERE id_film=?";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idFilm);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Gagal menghapus data: " + e.getMessage());
        }
    }
}
