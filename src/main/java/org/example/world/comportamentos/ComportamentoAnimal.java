package org.example.world.comportamentos;

import org.example.world.Tile;
import org.example.world.animais.Animal;

import java.util.ArrayList;

public class ComportamentoAnimal {
    private double prioridadeAlimento; /**Prioridade em encontrar comida      **/
    private double tendenciaExploracao;/** Tendência a explorar **/
    private double economiaEnergia;/** Evitar gastar calorias desnecessariamente **/
    private double tendenciaReproducao; /** Prioridade para reprodução **/


    public ComportamentoAnimal(double prioridadeAlimento,
                               double tendenciaExploracao,
                               double economiaEnergia,
                               double tendenciaReproducao) {

        if (!geneValido(prioridadeAlimento) ||
                !geneValido(tendenciaExploracao) ||
                !geneValido(economiaEnergia) ||
                !geneValido(tendenciaReproducao)) {
            throw new IllegalArgumentException("Os genes devem estar entre 0 e 1");
        }

        this.prioridadeAlimento = prioridadeAlimento;
        this.tendenciaExploracao = tendenciaExploracao;
        this.economiaEnergia = economiaEnergia;
        this.tendenciaReproducao = tendenciaReproducao;
    }


    public ComportamentoAnimal() {
        this(Math.random(), Math.random(), Math.random(), Math.random());
    }
    private boolean geneValido(double gene) {
        return Double.isFinite(gene) && gene >= 0 && gene <= 1;
    }
    private ArrayList<Tile> encontrarLocaisDesconhecidos(Animal animal) {
        ArrayList<Tile> locais = new ArrayList<>();

        Tile[][] tiles = animal.getMundo().getTiles();

        int xAtual = animal.getX_atual();
        int yAtual = animal.getY_atual();

        for (int y = yAtual - 1; y <= yAtual + 1; y++) {
            for (int x = xAtual - 1; x <= xAtual + 1; x++) {

                if (y < 0 || y >= tiles.length ||
                        x < 0 || x >= tiles[y].length) {
                    continue;
                }

                Tile tile = tiles[y][x];

                if (!animal.getLocaisVisitados().contains(tile)) {
                    locais.add(tile);
                }
            }
        }

        return locais;
    }
    private Tile encontrarAlimento(Animal animal) {
        for (Tile tile : animal.getMemoria()) {
            if (!tile.getMacas().isEmpty()) {
                return tile;
            }
        }

        return null;
    }
    private void moverAte(Animal animal, Tile destino) {
        int x = animal.getX_atual();
        int y = animal.getY_atual();

        int novoX = x + Integer.compare(destino.getX(), x);
        int novoY = y + Integer.compare(destino.getY(), y);

        animal.mover(novoX, novoY);
    }
    private void explorar(Animal animal) {
        ArrayList<Tile> locais = encontrarLocaisDesconhecidos(animal);

        if (locais.isEmpty()) {
            return;
        }

        int indice = (int) (Math.random() * locais.size());

        Tile destino = locais.get(indice);

        moverAte(animal, destino);
    }
    public ComportamentoAnimal cruzar(ComportamentoAnimal outro) {
        double novoAlimento = herdarGene(prioridadeAlimento, outro.prioridadeAlimento);
        double novaExploracao = herdarGene(tendenciaExploracao, outro.tendenciaExploracao);
        double novaEconomia = herdarGene(economiaEnergia, outro.economiaEnergia);
        double novaReproducao = herdarGene(tendenciaReproducao, outro.tendenciaReproducao);

        return new ComportamentoAnimal(
                novoAlimento,
                novaExploracao,
                novaEconomia,
                novaReproducao
        );
    }
    private ArrayList<Animal> encontrarParceiros(Animal animal) {
        ArrayList<Animal> parceiros = new ArrayList<>();


        for (Animal outro : animal.getMundo().getAnimais()) {
            if (animal.podeReproduzir(outro)
                    && animal.getCalorias() > 20
                    && outro.getCalorias() > 20
                    && !outro.jaReproduziuNesteCiclo()) {
                parceiros.add(outro);
            }


        }

        return parceiros;
    }
    private void tentarReproduzir(Animal animal) {
        if (animal.jaReproduziuNesteCiclo()) return;

        ArrayList<Animal> parceiros = encontrarParceiros(animal);

        if (parceiros.isEmpty()) return;

        double chanceReproducao = tendenciaReproducao;
        /** Chance de reprodução com base na tendencia **/
        if (Math.random() < chanceReproducao) {
            int indice = (int) (Math.random() * parceiros.size());
            Animal parceiro = parceiros.get(indice);

            animal.reproduzir(parceiro);
        }
    }
    private double herdarGene(double genePai, double geneMae) {
        double gene = Math.random() < 0.5 ? genePai : geneMae;
        /** 50% de herdar de cada pai **/
        if (Math.random() < 0.05) {
            gene += (Math.random() * 0.2) - 0.1;
        } /** 5% de mutação **/

        return Math.max(0, Math.min(1, gene));
    }
    public void agir(Animal animal) {
        if (!animal.isVivo()) {
            return;
        }



        animal.registrarVisita();

        tentarReproduzir(animal);

        if (!animal.isVivo()) return;

        Tile tileAtual = animal.getTileAtual();

        if (!tileAtual.getMacas().isEmpty()) {
            animal.alimentar(tileAtual);
            return;
        }

        Tile alimento = encontrarAlimento(animal);

        if (alimento != null) {
            double chanceBuscarAlimento = 0.25 + (prioridadeAlimento * 0.75);

            if (Math.random() < chanceBuscarAlimento) {
                moverAte(animal, alimento);
                return;
            }
        }

        animal.vasculhar();

        if (!animal.isVivo()) return;

        double chanceExplorar = 0.25 + (tendenciaExploracao * 0.75);


        chanceExplorar *= (1 - economiaEnergia * 0.5);

        if (Math.random() < chanceExplorar) {
            explorar(animal);
        }
    }

    public double getPrioridadeAlimento() {
        return prioridadeAlimento;
    }

    public double getTendenciaReproducao() {
        return tendenciaReproducao;
    }

    public double getEconomiaEnergia() {
        return economiaEnergia;
    }

    public double getTendenciaExploracao() {
        return tendenciaExploracao;
    }
}
