package org.example.window.elementos;

import org.example.world.Mundo;
import org.example.world.Tile;
import org.example.world.animais.Animal;
import org.example.world.animais.Coelho;
import org.example.world.comportamentos.ComportamentoAnimal;

import javax.swing.*;
import java.awt.*;

public class PainelInfo extends JPanel {
    private Mundo mundo;
    private JLabel quantidadeAnimais;
    private JTextArea informacoesCoelhos;
    private Tile tileSelecionado;
    private JLabel tileCoordenadas;
    private JLabel tileTerreno;
    private JLabel tileFertilidade;
    private JLabel tileUmidade;
    private JLabel tileFrutas;
    private JLabel tileQuantidadeFrutas;
    public void atualizarInformacoes() {
        quantidadeAnimais.setText(
                "Quantidade de Animais: " + mundo.getAnimais().size()
        );

        if (tileSelecionado != null) {
            atualizarTile(tileSelecionado);
        }
    }

    public void atualizarTile(Tile tile) {
        this.tileSelecionado = tile;
        tileCoordenadas.setText("Coordenadas: X: " + tile.getX() + " | Y: " + tile.getY() );

        tileTerreno.setText("Terreno: " + tile.getTipoTerreno());
        tileFertilidade.setText("Fertilidade: " + tile.getFertilidade());
        tileUmidade.setText("Umidade: " + tile.getUmidade());

        tileFrutas.setText("Possui frutas: " + (tile.isTemFrutas() ? "Sim" : "Não"));
        tileQuantidadeFrutas.setText("Quantidade de frutas: " + tile.getMacas().size());
        atualizarCoelhos();

    }

    public PainelInfo(Mundo mundo) {
        this.mundo = mundo;
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setPreferredSize(new Dimension(250, 600));
        add(new JLabel("Informações do Mundo"));
        add(new JLabel("Quantidade de Tiles: " + mundo.getQuantidadeTotalTiles()));
        quantidadeAnimais = new JLabel(
                "Quantidade de Animais: " + mundo.getAnimais().size()
        );

        setBorder(BorderFactory.createLineBorder(Color.BLACK, 2));
        add(new JLabel("Informações Tile:"));
        tileCoordenadas = new JLabel("Coordenadas: -");
        tileTerreno = new JLabel("Terreno: -");
        tileFertilidade = new JLabel("Fertilidade: -");
        tileUmidade = new JLabel("Umidade: -");
        tileFrutas = new JLabel("Possui frutas: -");
        tileQuantidadeFrutas = new JLabel("Quantidade de frutas: -");
        add(quantidadeAnimais);
        add(tileCoordenadas);
        add(tileTerreno);
        add(tileFertilidade);
        add(tileUmidade);
        add(tileFrutas);
        add(tileQuantidadeFrutas);

        add(new JLabel("Informações Animal do tile:"));
        add(new JLabel("Coelhos no Tile:"));

        informacoesCoelhos = new JTextArea();
        informacoesCoelhos.setEditable(false);
        informacoesCoelhos.setLineWrap(true);
        informacoesCoelhos.setWrapStyleWord(true);

        add(new JScrollPane(informacoesCoelhos));


    }

    private void atualizarCoelhos() {
        StringBuilder texto = new StringBuilder();

        for (Animal animal : mundo.getAnimais()) {
            if (animal.getX_atual() == tileSelecionado.getX() &&
                    animal.getY_atual() == tileSelecionado.getY()) {

                if (animal instanceof Coelho coelho) {
                    ComportamentoAnimal comportamento = coelho.getComportamento();

                    texto.append("Nome: ").append(coelho.getNome()).append("\n");
                    texto.append("Idade: ").append(coelho.getIdade()).append("\n");
                    texto.append("Calorias: ").append(coelho.getCalorias()).append("\n");

                    texto.append("Prioridade alimentar: ")
                            .append(comportamento.getPrioridadeAlimento()).append("\n");

                    texto.append("Tendência à exploração: ")
                            .append(comportamento.getTendenciaExploracao()).append("\n");

                    texto.append("Economia de energia: ")
                            .append(comportamento.getEconomiaEnergia()).append("\n");

                    texto.append("Tendência à reprodução: ")
                            .append(comportamento.getTendenciaReproducao()).append("\n");

                    texto.append("-------------------------\n");
                }
            }
        }

        if (texto.isEmpty()) {
            texto.append("Nenhum coelho neste tile.");
        }

        informacoesCoelhos.setText(texto.toString());
    }
    public void exibirResultadoFinal(Animal animal) {
        StringBuilder texto = new StringBuilder();

        texto.append("SIMULAÇÃO ENCERRADA!\n\n");

        if (animal == null) {
            texto.append("Nenhum coelho sobreviveu.");
        } else if (animal instanceof Coelho coelho) {
            ComportamentoAnimal comportamento = coelho.getComportamento();

            texto.append("Coelho mais longevo\n\n");
            texto.append("Nome: ").append(coelho.getNome()).append("\n");
            texto.append("Idade: ").append(coelho.getIdade()).append("\n");
            texto.append("Calorias: ").append(coelho.getCalorias()).append("\n\n");

            texto.append("Características genéticas:\n");
            texto.append("Prioridade alimentar: ")
                    .append(comportamento.getPrioridadeAlimento()).append("\n");
            texto.append("Tendência à exploração: ")
                    .append(comportamento.getTendenciaExploracao()).append("\n");
            texto.append("Economia de energia: ")
                    .append(comportamento.getEconomiaEnergia()).append("\n");
            texto.append("Tendência à reprodução: ")
                    .append(comportamento.getTendenciaReproducao()).append("\n");
        }

        informacoesCoelhos.setText(texto.toString());
    }


}

