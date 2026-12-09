package org.example.world.animais;

import org.example.world.Mundo;
import org.example.world.comportamentos.ComportamentoAnimal;

import java.awt.image.BufferedImage;

public class Coelho extends Animal{

    private ComportamentoAnimal comportamento;
    private String nome;
    /** Normal genes aleatorios **/
    public Coelho(int idade, Mundo mundo, int calorias, int caloriasMaximas,
                  int xAtual, int yAtual, BufferedImage imagem, String nome) {
        this(idade, mundo, calorias, caloriasMaximas, xAtual, yAtual,
                imagem, nome, new ComportamentoAnimal());
    }
    /** filhote genes herdados **/
    public Coelho(int idade, Mundo mundo, int calorias, int caloriasMaximas,
                  int xAtual, int yAtual, BufferedImage imagem, String nome,
                  ComportamentoAnimal comportamento) {
        super(idade, mundo, calorias, caloriasMaximas, xAtual, yAtual, imagem);
        this.nome = nome;
        this.comportamento = comportamento;
    }
    @Override
    public void agir() {
        comportamento.agir(this);
    }
    @Override
    protected Animal criarFilhote(Animal outro) {
        Coelho parceiro = (Coelho) outro;

        ComportamentoAnimal novoComportamento =
                comportamento.cruzar(parceiro.getComportamento());

        return new Coelho(
                0,
                getMundo(),
                50,
                100,
                getX_atual(),
                getY_atual(),
                null,
                "Coelho filhote",
                novoComportamento
        );
    }
    public ComportamentoAnimal getComportamento() {
        return comportamento;
    }
    public String getNome() {
        return nome;
    }
}
