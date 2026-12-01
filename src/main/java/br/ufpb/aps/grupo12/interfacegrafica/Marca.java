package br.ufpb.aps.grupo12.interfacegrafica;

import java.awt.*;
import java.awt.geom.*;
import java.awt.image.BufferedImage;
import javax.swing.*;

/**
 * Logotipo do StockFlow, desenhado em Java2D (sem arquivo de imagem): um "S" formado por
 * duas placas inclinadas que se cruzam — a entrada e a saída do estoque.
 */
final class Marca {
    private Marca() {}

    static final Color ROXO = new Color(0xB45CFF);
    static final Color ROXO_CLARO = new Color(0xD08CFF);
    static final Color INDIGO = new Color(0x6D6BFF);
    static final Color CIANO = new Color(0x22D3EE);
    static final Color LAVANDA = new Color(0xC7D2FE);

    // Placa de cima em coordenadas de uma caixa 224 x 259; a de baixo é a mesma girada 180°.
    private static final double[][] PLACA = {{0, 64}, {127, 0}, {217, 44}, {27, 152}, {0, 127}};
    private static final double LARGURA = 224, ALTURA = 259, APROXIMA = 24;

    private static Shape placa(boolean debaixo) {
        Path2D p = new Path2D.Double();
        for (int i = 0; i < PLACA.length; i++) {
            double x = debaixo ? LARGURA - PLACA[i][0] : PLACA[i][0];
            double y = debaixo ? ALTURA - PLACA[i][1] - APROXIMA : PLACA[i][1];
            if (i == 0) p.moveTo(x, y); else p.lineTo(x, y);
        }
        p.closePath();
        // cantos arredondados: contorno com junção redonda somado à forma
        Area a = new Area(p);
        a.add(new Area(new BasicStroke(26f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND).createStrokedShape(p)));
        return a;
    }

    /** Desenha o símbolo com altura {@code altura}, a partir de (x, y). */
    static void desenharSimbolo(Graphics2D g0, double x, double y, double altura) {
        Graphics2D g = (Graphics2D) g0.create();
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        double margem = 13; // metade do contorno que arredonda os cantos
        double esc = altura / (ALTURA - APROXIMA + 2 * margem);
        g.translate(x + margem * esc, y + margem * esc);
        g.scale(esc, esc);
        Shape cima = placa(false), baixo = placa(true);
        // brilho em volta do símbolo (camadas translúcidas, do maior para o menor)
        Area tudo = new Area(cima);
        tudo.add(new Area(baixo));
        for (int i = 6; i >= 1; i--) {
            g.setColor(new Color(0x8B, 0x5C, 0xF6, 9));
            g.fill(new BasicStroke(i * 9f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND).createStrokedShape(tudo));
        }
        g.setPaint(new GradientPaint(0, 0, ROXO, 217, 152, INDIGO));
        g.fill(cima);
        g.setPaint(new GradientPaint(7, 83, INDIGO, 224, 235, CIANO));
        g.fill(baixo);
        Area cruzamento = new Area(cima);
        cruzamento.intersect(new Area(baixo));
        g.setColor(new Color(40, 20, 120, 110));
        g.fill(cruzamento);
        g.setPaint(new GradientPaint(0, 0, new Color(255, 255, 255, 45), 0, 70, new Color(255, 255, 255, 0)));
        g.fill(cima);
        g.dispose();
    }

    static int larguraSimbolo(int altura) {
        return (int) Math.round(altura * (LARGURA + 26) / (ALTURA - APROXIMA + 26));
    }

    /** Só o símbolo, como componente Swing. */
    static JComponent icone(int altura) {
        JComponent c = new JComponent() {
            @Override protected void paintComponent(Graphics g) { desenharSimbolo((Graphics2D) g, 0, 0, altura); }
        };
        Dimension d = new Dimension(larguraSimbolo(altura), altura);
        c.setPreferredSize(d);
        c.setMaximumSize(d);
        return c;
    }

    /** Imagem do símbolo para o ícone da janela e da barra de tarefas. */
    static java.util.List<Image> iconesJanela() {
        java.util.List<Image> r = new java.util.ArrayList<>();
        for (int t : new int[]{16, 32, 48, 64, 128}) {
            BufferedImage img = new BufferedImage(t, t, BufferedImage.TYPE_INT_ARGB);
            Graphics2D g = img.createGraphics();
            int h = (int) Math.round(t * 0.92);
            desenharSimbolo(g, (t - larguraSimbolo(h)) / 2.0, (t - h) / 2.0, h);
            g.dispose();
            r.add(img);
        }
        return r;
    }

    /** Símbolo + "StockFlow" (Flow em degradê roxo → azul) + "ESTOQUE & VENDAS". */
    static JPanel criar(boolean claro) {
        JPanel p = new JPanel(new BorderLayout(10, 0));
        p.setOpaque(false);
        JPanel caixaIcone = new JPanel(new GridBagLayout());
        caixaIcone.setOpaque(false);
        caixaIcone.add(icone(44));
        p.add(caixaIcone, BorderLayout.WEST);
        JComponent texto = new JComponent() {
            @Override protected void paintComponent(Graphics g0) {
                Graphics2D g = (Graphics2D) g0.create();
                g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
                g.setFont(Tema.titulo(23));
                FontMetrics fm = g.getFontMetrics();
                int base = 24;
                g.setColor(claro ? Color.WHITE : Tema.TEXTO);
                g.drawString("Stock", 0, base);
                int x = fm.stringWidth("Stock");
                int w = fm.stringWidth("Flow");
                g.setPaint(new LinearGradientPaint(x, 0, x + w, 0, new float[]{0f, 0.5f, 1f},
                    new Color[]{ROXO_CLARO, new Color(0x8B8BFF), new Color(0x38D5FF)}));
                g.drawString("Flow", x, base);
                g.setFont(Tema.sans(10f, Font.BOLD));
                g.setColor(claro ? LAVANDA : Tema.TEXTO_SUAVE);
                desenharEspacado(g, "ESTOQUE & VENDAS", 1, base + 17, 2.3f);
                g.dispose();
            }
        };
        texto.setPreferredSize(new Dimension(160, 46));
        p.add(texto, BorderLayout.CENTER);
        return p;
    }

    private static void desenharEspacado(Graphics2D g, String s, float x, float y, float espaco) {
        FontMetrics fm = g.getFontMetrics();
        for (char ch : s.toCharArray()) {
            g.drawString(String.valueOf(ch), x, y);
            x += fm.charWidth(ch) + espaco;
        }
    }
}
