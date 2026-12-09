package org.example.window.elementos;

import org.example.world.Mundo;
import org.example.world.Tile;
import org.example.world.animais.Animal;

import javax.swing.*;
import java.awt.*;
import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.Random;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class PainelMundo extends JPanel {
    private int quantidadetiles;
    private Tile[][] tiles;
    private BufferedImage imagemMaca;
    private PainelInfo painelInfo;
    private Mundo mundo;
    private BufferedImage imagemCoelho;



    @Override
    protected void paintComponent(Graphics g) {
        int tamanho_tile_x = getWidth() / quantidadetiles;
        int tamanho_tile_y = getHeight() / quantidadetiles;
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;

        for (int linha = 0; linha < quantidadetiles; linha++) {
            for(int coluna = 0;coluna < quantidadetiles; coluna++) {
                Tile tile = tiles[linha][coluna]; /** Pega cada tile da matriz e desenha**/


                int x = coluna * tamanho_tile_x;
                int y = linha * tamanho_tile_y;



                if (tile.getTipoTerreno().equals("Grama")) {
                    g2d.setColor(Color.GREEN);
                }
                g2d.fillRect(x, y, tamanho_tile_x, tamanho_tile_y);
                if (tile.isTemFrutas() && imagemMaca != null){
                    g2d.drawImage(imagemMaca, x + 3, y + 3, 25, 25, null);
                }
                g2d.setColor(Color.BLACK);
                g2d.drawRect(x, y, tamanho_tile_x, tamanho_tile_y);
            }
        }
        for (Animal animal : mundo.getAnimais()) {


            int x = animal.getX_atual() * tamanho_tile_x;
            int y = animal.getY_atual() * tamanho_tile_y;

            int larguraCoelho = 40;
            int alturaCoelho = 40;

            if (imagemCoelho != null) {
                g2d.drawImage(
                        imagemCoelho,
                        x + (tamanho_tile_x - larguraCoelho) / 2,
                        y + (tamanho_tile_y - alturaCoelho) / 2,
                        larguraCoelho,
                        alturaCoelho,
                        null
                );
            }
        }
    }

    public PainelMundo(Mundo mundo,PainelInfo painelInfo) {
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setPreferredSize(new Dimension(800, 600));

        try {
            imagemMaca = ImageIO.read(
                    getClass().getResource("/imagens/Maca.png")
            );
        } catch (IOException | IllegalArgumentException e) {
            System.out.println("Erro ao carregar imagem da maçã.");
        }
        try {
            imagemCoelho = ImageIO.read(
                    getClass().getResource("/imagens/Coelho.png")
            );
        } catch (IOException | IllegalArgumentException e) {
            System.out.println("Erro ao carregar imagem do coelho.");
        }
        this.quantidadetiles = mundo.getQuantidadeTiles();
        this.tiles = mundo.getTiles();
        this.painelInfo = painelInfo;
        this.mundo = mundo;

        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int quantidadeTiles = mundo.getQuantidadeTiles();

                int tamanhoTileX = getWidth() / quantidadeTiles;
                int tamanhoTileY = getHeight() / quantidadeTiles;

                int x = e.getX() / tamanhoTileX;
                int y = e.getY() / tamanhoTileY;

                Tile tile = mundo.getTiles()[y][x];

                painelInfo.atualizarTile(tile);
            }
        });


        }



}


