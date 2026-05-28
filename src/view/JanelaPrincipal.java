package view;

import java.awt.*;
import java.awt.event.*;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;
import javax.swing.*;

public class JanelaPrincipal
{
    public JanelaPrincipal()
    {
        JFrame frame = new JFrame("Controle e Registro de Despesas");
        frame.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);

        JPanel panel = new JPanel();
        panel.setOpaque(true);
        panel.setBackground(new Color(230, 242, 255));
        panel.setPreferredSize(new Dimension(1280, 720));

        JMenuBar menuBar = new JMenuBar();
        menuBar.setOpaque(true);
        menuBar.setBackground(new Color(255, 255, 255));
        menuBar.setPreferredSize(new Dimension(200, 35));

        JMenu menuArquivo = new JMenu("Arquivo");
        JMenu menuAjuda = new JMenu("Ajuda");

        JMenuItem itemInserir = new JMenuItem("Cadastrar");
        JMenuItem itemListar = new JMenuItem("Listar");
        JMenuItem itemAlterar = new JMenuItem("Alterar");
        JMenuItem itemExcluir = new JMenuItem("Excluir");
        JMenuItem itemSair = new JMenuItem("Sair");
        JMenuItem itemBuscarEntreDatas = new JMenuItem("Buscar Entre Datas");
        JMenuItem itemSobre = new JMenuItem("Sobre");

        try
        {
            Image img = ImageIO.read(new File("/home/tiago/Imagens/Banner.png"));
            ImageIcon icon = new ImageIcon(img.getScaledInstance(1280, 720, Image.SCALE_DEFAULT));
            JLabel label = new JLabel(icon);
            panel.add(label);
        } catch(IOException e)
        {
            JOptionPane.showMessageDialog(frame, "Erro:" + e.getMessage(), "Aviso",
                    JOptionPane.ERROR_MESSAGE);
        }

        menuBar.add(menuArquivo);
        menuBar.add(menuAjuda);

        menuAjuda.add(itemSobre);
        itemSobre.setToolTipText("Informação sobre o programa");

        menuArquivo.add(itemInserir);
        itemInserir.setToolTipText("Cadastre uma nova despesa");

        menuArquivo.add(itemListar);
        itemListar.setToolTipText("Liste os dados cadastrados");

        menuArquivo.add(itemAlterar);
        itemAlterar.setToolTipText("Altere dados cadastrados");

        menuArquivo.add(itemExcluir);
        itemExcluir.setToolTipText("Exclua uma registro cadastrado");

        menuArquivo.add(itemBuscarEntreDatas);
        itemBuscarEntreDatas.setToolTipText("Busque registros de intervalo entre datas");

        menuArquivo.addSeparator();

        menuArquivo.add(itemSair);
        itemSair.setToolTipText("Saia do programa");

        frame.getContentPane().add(panel, BorderLayout.CENTER);
        frame.setJMenuBar(menuBar);

        frame.pack();
        frame.setResizable(false);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        itemInserir.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e)
            {
                new JanelaCadastrarDados(frame);
            }
        });

        itemListar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e)
            {
                new JanelaListarDados(frame);
            }
        });

        itemAlterar.addActionListener(new ActionListener () {
            @Override
            public void actionPerformed(ActionEvent e)
            {
                new JanelaAlterarDados(frame);
            }
        });

        itemExcluir.addActionListener(new ActionListener () {
            @Override
            public void actionPerformed(ActionEvent e) {
                new JanelaExcluirDados(frame);
            }
        });

        itemBuscarEntreDatas.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new JanelaEntreDatas(frame);
            }
        });

        itemSobre.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e)
            {
                JOptionPane.showMessageDialog(frame, "Programa desenvolvido para gerenciamento de despesas " +
                                "e receitas.", "Sobre",
                        JOptionPane.INFORMATION_MESSAGE);
            }
        });

        itemSair.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e)
            {
                int resposta = JOptionPane.showConfirmDialog(frame,"Deseja realmente sair?", "Confirmação",
                        JOptionPane.YES_NO_OPTION);
                if(resposta == JOptionPane.YES_OPTION)
                    System.exit(0);
            }
        });

        frame.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e)
            {
                int resposta = JOptionPane.showConfirmDialog(frame, "Deseja realmente sair?", "Confirmação",
                        JOptionPane.YES_NO_OPTION);
                if(resposta == JOptionPane.YES_OPTION)
                {
                    System.exit(0);
                }
            }
        });
    }
}
