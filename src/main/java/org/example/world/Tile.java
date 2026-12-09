package org.example.world;

import org.example.world.fruitas.Maca;

import java.util.ArrayList;

public class Tile {

    private int x;
    private int y;
    private String tipoTerreno;
    private int fertilidade;
    private int umidade;
    private boolean temFrutas;
    private ArrayList<Maca> macas;

    public String getTipoTerreno() {
        return tipoTerreno;
    }

    public void setTipoTerreno(String tipoTerreno) {
        this.tipoTerreno = tipoTerreno;
    }

    public int getFertilidade() {
        return fertilidade;
    }

    public void setFertilidade(int fertilidade) {
        this.fertilidade = fertilidade;
    }

    public int getUmidade() {
        return umidade;
    }

    public void setUmidade(int umidade) {
        this.umidade = umidade;
    }

    public boolean isTemFrutas() {
        return temFrutas;
    }

    public void setTemFrutas(boolean temFrutas) {
        this.temFrutas = temFrutas;
    }

    public ArrayList<Maca> getMacas() {
        return macas;
    }

    public void setMacas(ArrayList<Maca> macas) {
        this.macas = macas;
        this.temFrutas = !macas.isEmpty();
    }

    public Tile(int x, int y, String tipoTerreno,
                int fertilidade, int umidade,ArrayList<Maca> macas) {
        this.macas = macas;
        this.temFrutas = !macas.isEmpty();
        this.x = x;
        this.y = y;
        this.tipoTerreno = tipoTerreno;
        this.fertilidade = fertilidade;
        this.umidade = umidade;




    }


    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }
}