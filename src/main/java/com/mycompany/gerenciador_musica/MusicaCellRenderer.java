
package com.mycompany.gerenciador_musica;

import java.awt.*;
import javax.swing.*;

public class MusicaCellRenderer extends JPanel implements ListCellRenderer<Musica> {

    private final JLabel nome = new JLabel();
    private final JLabel artista = new JLabel();
    private boolean selecionado;
    private static final int TAM = 56;   // lado da capa em pixels
    private final java.util.Map<String, Icon> cache = new java.util.HashMap<>();
    private final JLabel imagem = new JLabel();

    public MusicaCellRenderer() {
        setLayout(new BorderLayout(12, 0));
        setOpaque(false);
        setBorder(BorderFactory.createEmptyBorder(10, 12, 10, 16));

        nome.setFont(nome.getFont().deriveFont(Font.BOLD, 14f));
        nome.setForeground(Tema.TEXTO);
        artista.setFont(artista.getFont().deriveFont(Font.PLAIN, 12f));
        artista.setForeground(Tema.TEXTO_SECUNDARIO);

        JPanel textos = new JPanel();
        textos.setLayout(new BoxLayout(textos, BoxLayout.Y_AXIS));
        textos.setOpaque(false);
        textos.add(nome);
        textos.add(artista);

        imagem.setPreferredSize(new Dimension(TAM, TAM));

        add(imagem, BorderLayout.WEST);
        add(textos, BorderLayout.CENTER);
    }
    
    private Icon carregarCapa(String arquivo) {
        if (arquivo == null) return null;
        return cache.computeIfAbsent(arquivo, a -> {
            java.net.URL url = getClass().getResource("/com/mycompany/gerenciador_musica/" + a);
            if (url == null) return null;   // arquivo não achado: fica sem capa
            Image img = new ImageIcon(url).getImage()
                    .getScaledInstance(TAM, TAM, Image.SCALE_SMOOTH);
            return new ImageIcon(img);
        });
    }

    @Override
    public Component getListCellRendererComponent(JList<? extends Musica> lista,Musica m, int indice, boolean isSelected, boolean temFoco) {
        nome.setText(m.getNome());
        artista.setText(m.getArtista());
        selecionado = isSelected;
        imagem.setIcon(carregarCapa(m.getCapa())); 
        return this;
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setColor(selecionado ? Tema.CARTA_SELECIONADA : Tema.CARTA);
        // começa 4px abaixo e termina 4px antes: é o espaço entre os cartões
        g2.fillRoundRect(0, 4, getWidth(), getHeight() - 8, 16, 16);
        g2.dispose();
        super.paintComponent(g);
    }
}
