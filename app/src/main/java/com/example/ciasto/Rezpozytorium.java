package com.example.ciasto;

import java.util.ArrayList;

public class Rezpozytorium {
    private static ArrayList<Przepis> przepisy;
    private static void wygenerujPrzepisy(){
        przepisy = new ArrayList<>();
        przepisy.add(
                new Przepis("galaretka", "deser", R.drawable.galaretka, "woda", "pyszna galaretka"));
        przepisy.add(
                new Przepis("kopiec", "ciastka", R.drawable.kopiec, "mąka", "przepyszny górzasty kopiec!!!!"));
        przepisy.add(
                new Przepis("kremowka", "ciastka", R.drawable.kremowka, "mąka,woda", "przepyszna kremowa papieska kremowka!!!!"));
        przepisy.add(
                new Przepis("lody", "deser", R.drawable.lody, "utleniacz,woda", "smaczne lody lane w waflu"));
        przepisy.add(
                new Przepis("mieso", "pokarm", R.drawable.mieso, "mięso", "surowe schab mmmm pychota!!!"));
        przepisy.add(
                new Przepis("paprykarz", "pokarm", R.drawable.paprykarz, "papryka skrobia ziemniaczana", "smaczny paprykarz prosto z puszki"));
        przepisy.add(
                new Przepis("piernik", "deser", R.drawable.piernik, "mąka,woda,piernik,starość", "piernik stary ale jary"));
        przepisy.add(
                new Przepis("sernik", "deser", R.drawable.sernik, "mąka,woda,ser", "serniczek serniczek przpeyszny"));
        przepisy.add(
                new Przepis("sok", "trunki", R.drawable.sok, "sok,woda", "dobry soczysty sok"));
        przepisy.add(
                new Przepis("woda", "trunki", R.drawable.woda, "woda", "woda"));
    }
    public static ArrayList<Przepis> zwrocPrzepisy(){
        wygenerujPrzepisy();
        return przepisy;
    }
    public static ArrayList<Przepis> zwrocPrzepisywKategori(String kategoria){
        wygenerujPrzepisy();
        ArrayList<Przepis> wybranePrzepisy = new ArrayList<>();
        for (Przepis przepis:przepisy){
            if (przepis.getKategoria().equals(kategoria)){
                wybranePrzepisy.add(przepis);
            }
        }
        return wybranePrzepisy;
    }
}
