package org.example.world;

import org.example.world.animais.Animal;
import org.example.world.fruitas.Maca;

import java.util.ArrayList;
import java.util.Random;

public class Mundo {
    private int quantidadeTiles;
    private Animal coelhoMaisSobreviveu;
    private int tamanho_tiles;
    private Tile[][] tiles;
    private ArrayList<Animal> animais = new ArrayList<>();

    public Mundo(int quantidadeTiles, int tamanho_tiles) {
        this.quantidadeTiles = quantidadeTiles;
        this.tiles = new Tile[quantidadeTiles][quantidadeTiles];
        this.tamanho_tiles = tamanho_tiles;
        gerarTiles();
    }
    public void adicionarAnimal(Animal animal) {
        animais.add(animal);
    }
    private ArrayList<Maca> geraMacas(Random rand) {
        int randomacas = rand.nextInt(100);
        ArrayList<Maca> macas = new ArrayList<>(randomacas);

        for (int i = 0; i < randomacas; i++) {
            macas.add(new Maca());
        }

        return macas;
    }
    private void gerarTiles() {
        Random rand = new Random();

        for (int y = 0; y < quantidadeTiles; y++) {
            for (int x = 0; x < quantidadeTiles; x++) {



                tiles[y][x] = new Tile(
                        x, y, "Grama", 80, 60, geraMacas(rand)
                );
            }
        }
    }
    public void atualizAranimais() {
        for (Animal animal : animais) {
            animal.setReproduziuNesteCiclo(false);
        }
        ArrayList<Animal> animaisAtual = new ArrayList<>(animais);

        for (Animal animal : animaisAtual) {
            if (animal.isVivo()) {
                animal.consumirEnergia();

                if (animal.isVivo()) {
                    animal.agir();
                }
            }

        }
        for (Animal animal : animais) {
            if (coelhoMaisSobreviveu == null ||
                    animal.getIdade() > coelhoMaisSobreviveu.getIdade()) {
                coelhoMaisSobreviveu = animal;
            }
        }
        animais.removeIf(animal -> !animal.isVivo());

    }


    public int getQuantidadeTiles() {
        return quantidadeTiles;
    }
    public int getQuantidadeTotalTiles() {
        return tiles.length * tiles[0].length;
    }

    public int getTamanhoTiles() {
        return tamanho_tiles;
    }

    public Tile[][] getTiles() {
        return tiles;
    }
    public ArrayList<Animal> getAnimais() {
        return animais;
    }

    public Animal getCoelhoMaisSobreviveu() {
        return coelhoMaisSobreviveu;
    }
}
