package org.example.world.animais;

import org.example.world.Mundo;
import org.example.world.Tile;
import org.example.world.fruitas.Maca;

import java.awt.image.BufferedImage;
import java.util.ArrayList;

public  abstract class Animal {
    private int idade;
    private Mundo mundo;
    private int calorias;
    private int caloriasMaximas;
    private int x_atual;
    private int y_atual;
    private boolean vivo = true;
    private BufferedImage imagem;
    private ArrayList<Tile> memoria = new ArrayList<>();
    private int custoMovimento = 2;
    private int custoVasculhar = 3;
    private ArrayList<Tile> locaisVisitados = new ArrayList<>();
    private boolean reproduziuNesteCiclo = false;
    private int custoMetabolico = 1;
    private int custoReproducao = 15;
    public boolean jaReproduziuNesteCiclo() {
        return reproduziuNesteCiclo;
    }
    public void consumirEnergia() {
        if (!vivo) return;

        idade++;
        gastarCalorias(custoMetabolico);
    }
    public abstract void agir();
    public void mover(int x_desejada, int y_desejada) {
        if (!vivo) {
            return;
        }

        /**Math.abs retorna o valor absoluto, ou seja
         * tira o sinal negativo assim qualquer conta
          tanto para voltar quanto para ir funcionam   **/
        if (Math.abs(x_desejada - x_atual) > 1 ||
                Math.abs(y_desejada - y_atual) > 1) {
            return;
        }
        if (x_desejada == x_atual && y_desejada == y_atual) {
            return;
        }
        if (!gastarCalorias(custoMovimento)) return;

        this.x_atual = x_desejada;
        this.y_atual = y_desejada;

    }
    public void registrarVisita() {
        Tile tileAtual = getTileAtual();

        if (!locaisVisitados.contains(tileAtual)) {
            locaisVisitados.add(tileAtual);
        }
    }
    public void vasculhar() {
        if (!vivo) {
            return;
        }

        if (!gastarCalorias(custoVasculhar)) return;

        Tile[][] tiles = mundo.getTiles();

        for (int y = y_atual - 1; y <= y_atual + 1; y++) {
            for (int x = x_atual - 1; x <= x_atual + 1; x++) {

                if (y < 0 || y >= tiles.length ||
                        x < 0 || x >= tiles[y].length) {
                    continue;
                }

                Tile tile = tiles[y][x];

                if (!tile.getMacas().isEmpty()) {
                    if (!memoria.contains(tile)) {
                        memoria.add(tile);
                    }
                } else {
                    memoria.remove(tile);
                }
            }
        }
    }

    public void comer(int caloriasAlimento) {
        if (!vivo) {
            return;
        }

        calorias += caloriasAlimento;

        if (calorias > caloriasMaximas) {
            this.calorias = caloriasMaximas;

        }

    }
    public void alimentar(Tile tile) {
        if (!vivo || tile.getMacas().isEmpty()) {
            return;
        }

        Maca maca = tile.getMacas().remove(0);

        comer(maca.getCalorias());

        tile.setTemFrutas(!tile.getMacas().isEmpty());
    }
    public boolean podeReproduzir(Animal outro) {
        if (outro == null || outro == this) return false;

        if (outro.getClass() != this.getClass()) return false;

        if (!this.vivo || !outro.vivo) return false;

        int distanciaX = Math.abs(this.x_atual - outro.x_atual);
        int distanciaY = Math.abs(this.y_atual - outro.y_atual);

        return Math.max(distanciaX, distanciaY) <= 1;
    }
    protected abstract Animal criarFilhote(Animal outro);
    public Animal reproduzir(Animal outro) {
        if (!podeReproduzir(outro)) return null;
        if (this.jaReproduziuNesteCiclo() ||
                outro.jaReproduziuNesteCiclo()) return null;

        if (calorias <= 20 || outro.calorias <= 20) return null;

        Animal filhote = criarFilhote(outro);

        if (filhote == null) return null;

        this.gastarCalorias(custoReproducao);
        outro.gastarCalorias(custoReproducao);
        this.setReproduziuNesteCiclo(true);
        outro.setReproduziuNesteCiclo(true);
        mundo.adicionarAnimal(filhote);

        return filhote;
    }
    public boolean gastarCalorias(int quantidade) {
        if (quantidade < 0) {
            throw new IllegalArgumentException("Quantidade não pode ser negativa");
        }

        if (!vivo || calorias < quantidade) {
            morrer();
            return false;
        }

        calorias -= quantidade;

        if (calorias == 0) {
            morrer();
        }

        return vivo;
    }

    public void morrer() {
        this.vivo = false;
    }
    public Animal(int idade, Mundo mundo, int calorias, int caloriasMaximas,int xAtual,
                  int yAtual, BufferedImage imagem) {
        this.idade = idade;
        this.mundo = mundo;
        this.calorias = calorias;
        this.caloriasMaximas = caloriasMaximas;
        this.x_atual = xAtual;
        this.y_atual = yAtual;
        this.imagem = imagem;

    }

    public void setReproduziuNesteCiclo(boolean valor) {
        reproduziuNesteCiclo = valor;
    }
    public ArrayList<Tile> getMemoria() {
        return memoria;
    }

    public boolean isVivo() {
        return vivo;
    }

    public int getCalorias() {
        return calorias;
    }

    public int getX_atual() {
        return x_atual;
    }
    public Tile getTileAtual() {
        return mundo.getTiles()[y_atual][x_atual];
    }

    public int getY_atual() {
        return y_atual;
    }

    public ArrayList<Tile> getLocaisVisitados() {
        return locaisVisitados;
    }

    public int getIdade() {
        return idade;
    }

    public Mundo getMundo() {
        return mundo;
    }
}
