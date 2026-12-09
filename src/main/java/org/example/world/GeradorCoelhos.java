package org.example.world;


import org.example.world.Mundo;
import org.example.world.animais.Coelho;

import java.util.Random;

public class GeradorCoelhos {

    public static void gerar(Mundo mundo, int quantidade) {
        Random random = new Random();

        for (int i = 0; i < quantidade; i++) {
            int x = random.nextInt(mundo.getQuantidadeTiles());
            int y = random.nextInt(mundo.getQuantidadeTiles());

            Coelho coelho = new Coelho(
                    0,
                    mundo,
                    100,
                    100,
                    x,
                    y,
                    null,
                    "Coelho " + (i + 1)
            );

            mundo.adicionarAnimal(coelho);
        }
    }
}
