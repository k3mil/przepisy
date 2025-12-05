package com.example.ciasto;

public class Przepis {
    private String nazwaPrzepisu;
    private String kategoria;
    private  int idObrazka;
    private String Skladniki;
    private String opis;
    public Przepis(String nazwaPrzepisu){
        this.nazwaPrzepisu = nazwaPrzepisu;
        kategoria = "Ciasta";
        Skladniki = "";
        opis = "";
        idObrazka = R.drawable.kopiec;
    }

    @Override
    public String toString() {
        return nazwaPrzepisu;
    }

    public Przepis(String nazwaPrzepisu, String kategoria, int idObrazka, String skladniki, String opis) {
        this.nazwaPrzepisu = nazwaPrzepisu;
        this.kategoria = kategoria;
        this.idObrazka = idObrazka;
        Skladniki = skladniki;
        this.opis = opis;
    }

    public String getNazwaPrzepisu() {
        return nazwaPrzepisu;
    }

    public void setNazwaPrzepisu(String nazwaPrzepisu) {
        this.nazwaPrzepisu = nazwaPrzepisu;
    }

    public String getKategoria() {
        return kategoria;
    }

    public void setKategoria(String kategoria) {
        this.kategoria = kategoria;
    }

    public int getIdObrazka() {
        return idObrazka;
    }

    public void setIdObrazka(int idObrazka) {
        this.idObrazka = idObrazka;
    }

    public String getSkladniki() {
        return Skladniki;
    }

    public void setSkladniki(String skladniki) {
        Skladniki = skladniki;
    }

    public String getOpis() {
        return opis;
    }

    public void setOpis(String opis) {
        this.opis = opis;
    }
}
