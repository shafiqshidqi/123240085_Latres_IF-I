package controller;

import model.Film;
import model.FilmDAO;
import java.util.List;

public class FilmController {
    private FilmDAO dao;

    public FilmController() {
        this.dao = new FilmDAO();
    }

    public void tambahFilm(String judul, float alur, float penokohan, float akting) {
        Film film = new Film(judul, alur, penokohan, akting);
        dao.tambah(film);
    }

    public List<Film> getAllFilm() {
        return dao.getAll();
    }

    public void updateFilm(int id, String judul, float alur, float penokohan, float akting) {
        Film film = new Film(id, judul, alur, penokohan, akting);
        dao.update(film);
    }

    public void deleteFilm(int id) {
        dao.delete(id);
    }
}
