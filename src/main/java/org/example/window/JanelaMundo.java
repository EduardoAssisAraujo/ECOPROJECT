package org.example.window;
import org.example.window.elementos.PainelInfo;
import org.example.window.elementos.PainelMundo;
import org.example.world.GeradorCoelhos;
import org.example.world.Mundo;

import javax.swing.*;
import java.awt.*;


public class JanelaMundo extends JFrame{
    Mundo mundo = new Mundo(8, 100);
    private Timer timer;


    PainelInfo painelInfo = new PainelInfo(mundo);
    PainelMundo painelMundo = new PainelMundo(mundo, painelInfo);


    public JanelaMundo() {
        setTitle("Simulação de Ecosistema");
        setSize(1050, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        GeradorCoelhos.gerar(mundo, 20);

        add(painelMundo, BorderLayout.CENTER);
        add(painelInfo, BorderLayout.EAST);

        pack();
        setLocationRelativeTo(null);
        setVisible(true);

        timer = new Timer(500, e -> {
            mundo.atualizAranimais();
            if (mundo.getAnimais().isEmpty()) {
                timer.stop();
                painelInfo.exibirResultadoFinal(mundo.getCoelhoMaisSobreviveu());
                painelMundo.repaint();
                painelInfo.repaint();
                return;
            }

            painelInfo.atualizarInformacoes();

            painelMundo.repaint();
            painelInfo.repaint();
        });

        timer.start();
    }
};
