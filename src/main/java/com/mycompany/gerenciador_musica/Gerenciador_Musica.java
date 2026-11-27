
package com.mycompany.gerenciador_musica;

public class Gerenciador_Musica {

    public static void main(String[] args) {

        java.awt.EventQueue.invokeLater(() -> {

            System.out.println("Iniciando aplicação...");

            try {
                Main tela = new Main();

                System.out.println("Construtor executado!");
                System.out.println("Tamanho: " + tela.getSize());

//                tela.setSize(1259, 681);
                tela.setBounds(100, 100, 1242, 681);
                tela.setLocationRelativeTo(null);
                tela.setVisible(true);
                tela.toFront();

                System.out.println("Janela aberta: " + tela.isShowing());

            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }
}
