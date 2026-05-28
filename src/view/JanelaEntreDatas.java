package view;

import utils.ConverteData;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.time.LocalDate;

public class JanelaEntreDatas extends JDialog
{
    public JanelaEntreDatas(JFrame janelaPai)
    {
        super(janelaPai, "Busca de Intervalo de Datas", ModalityType.APPLICATION_MODAL);
        JPanel panel = new JPanel();
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        panel.setLayout(null);
        panel.setBackground(new Color(230, 242, 255));
        setSize(new Dimension(550, 400));

        Font font = new Font("Arial", Font.PLAIN, 14);

        JLabel labelPrimeiraData = new JLabel("Primeira data:");
        labelPrimeiraData.setFont(font);
        labelPrimeiraData.setBounds(10, 20, 165, 20);
        panel.add(labelPrimeiraData);

        JTextField txtPrimeiraData = new JTextField();
        txtPrimeiraData.setSelectionColor(new Color(100, 200, 255));
        txtPrimeiraData.setOpaque(true);
        txtPrimeiraData.setBackground(new Color(255, 255, 255));
        txtPrimeiraData.setBounds(110, 20, 100, 20);
        panel.add(txtPrimeiraData);

        JLabel labelSegundaData = new JLabel("Segunda data:");
        labelSegundaData.setFont(font);
        labelSegundaData.setBounds(10, 60, 165, 20);
        panel.add(labelSegundaData);

        JTextField txtSegundaData = new JTextField();
        txtSegundaData.setSelectionColor(new Color(100, 200, 255));
        txtSegundaData.setOpaque(true);
        txtSegundaData.setBackground(new Color(255, 255, 255));
        txtSegundaData.setBounds(110, 60, 100, 20);
        panel.add(txtSegundaData);

        JButton botaoBuscar = new JButton("Buscar");
        botaoBuscar.setBounds(325, 300, 95, 30);
        botaoBuscar.setFont(font);
        panel.add(botaoBuscar);

        JButton botaoCancelar = new JButton("Cancelar");
        botaoCancelar.setBounds(430, 300, 105, 30);
        botaoCancelar.setFont(font);
        panel.add(botaoCancelar);

        botaoBuscar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e)
            {
                String primeiraData = txtPrimeiraData.getText().trim(), segundaData = txtSegundaData.getText().trim();
                buscar(primeiraData, segundaData);
            }
        });

        botaoBuscar.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e)
            {
                if (e.getKeyCode() == KeyEvent.VK_ENTER)
                {
                    String primeiraData = txtPrimeiraData.getText().trim(), segundaData = txtSegundaData.getText().trim();
                    buscar(primeiraData, segundaData);
                }
            }
        });

        botaoCancelar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String primeiraData = txtPrimeiraData.getText().trim(), segundaData = txtSegundaData.getText().trim();

                if (primeiraData.isEmpty() || segundaData.isEmpty())
                {
                    int resposta = JOptionPane.showConfirmDialog(null, "Operação em andamento, sair?", "Aviso", JOptionPane.YES_NO_OPTION);

                    if (resposta == JOptionPane.YES_OPTION)
                    {
                        dispose();
                    }
                }
            }
        });

        botaoCancelar.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                String primeiraData = txtPrimeiraData.getText().trim(), segundaData = txtSegundaData.getText().trim();

                if (e.getKeyCode() == KeyEvent.VK_ENTER)
                {
                    if (!primeiraData.isEmpty() || !segundaData.isEmpty())
                    {
                        int resposta = JOptionPane.showConfirmDialog(null, "Operação em andamento, sair?", "Aviso", JOptionPane.YES_NO_OPTION);

                        if (resposta == JOptionPane.YES_OPTION)
                        {
                            dispose();
                        }
                    }
                }
            }
        });

        getContentPane().add(panel);

        setResizable(false);
        setLocationRelativeTo(null);
        setVisible(true);

    }

    public void buscar(String primeiraData, String segundaData)
    {
        LocalDate primeiraDataConvertida = ConverteData.converterData(primeiraData), segundaDataConvertida = ConverteData.converterData(segundaData);

        new JanelaListarEntreDatas(null, primeiraDataConvertida, segundaDataConvertida);
    }
}
