package model;

public class Film {
    private int idFilm;
    private String judul;
    private float alur;
    private float penokohan;
    private float akting;
    private float nilai;

    public Film() {}

    public Film(int idFilm, String judul, float alur, float penokohan, float akting) {
        this.idFilm = idFilm;
        this.judul = judul;
        this.alur = alur;
        this.penokohan = penokohan;
        this.akting = akting;
        this.nilai = (alur + penokohan + akting) / 3;
    }

    public Film(String judul, float alur, float penokohan, float akting) {
        this.judul = judul;
        this.alur = alur;
        this.penokohan = penokohan;
        this.akting = akting;
        this.nilai = (alur + penokohan + akting) / 3;
    }

    public int getIdFilm() { return idFilm; }
    public void setIdFilm(int idFilm) { this.idFilm = idFilm; }

    public String getJudul() { return judul; }
    public void setJudul(String judul) { this.judul = judul; }

    public float getAlur() { return alur; }
    public void setAlur(float alur) { this.alur = alur; }

    public float getPenokohan() { return penokohan; }
    public void setPenokohan(float penokohan) { this.penokohan = penokohan; }

    public float getAkting() { return akting; }
    public void setAkting(float akting) { this.akting = akting; }

    public float getNilai() { return nilai; }
    public void setNilai(float nilai) { this.nilai = nilai; }

    public void hitungNilai() {
        this.nilai = (this.alur + this.penokohan + this.akting) / 3;
    }
}
