package ba.etf.vvs;

public class Film {

    private String naziv;
    private String zanr;
    private int godinaProdukcije;

    public Film(String naziv, String zanr, int godinaProdukcije) {
        this.naziv = naziv;
        this.zanr = zanr;
        this.godinaProdukcije = godinaProdukcije;
    }

    public String getNaziv() {
        return naziv;
    }

    public String getZanr() {
        return zanr;
    }

    public int getGodinaProdukcije() {
        return godinaProdukcije;
    }
}