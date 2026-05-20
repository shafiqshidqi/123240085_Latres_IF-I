package model;

import java.util.List;

public interface FilmInterface {
    void tambah(Film film);
    List<Film> getAll();
    void update(Film film);
    void delete(int idFilm);
}
