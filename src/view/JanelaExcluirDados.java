package view;

import persistence.ExcluirDados;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class JanelaExcluirDados extends JDialog
{
    public JanelaExcluirDados(JFrame janelaPai)
    {
        super(janelaPai, "Excluir Registro", Dialog.ModalityType.APPLICATION_MODAL);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(new Dimension(550, 400));

        Font font = new Font("Arial", Font.PLAIN, 14);
        JPanel panel = new JPanel();

        panel.setBackground(new Color(230, 242, 255));
        panel.setLayout(null);

        JLabel labelId = new JLabel("Id:");
        labelId.setFont(font);
        labelId.setBounds(10, 20, 135, 20);
        panel.add(labelId);

        JTextField txtId = new JTextField();
        txtId.setSelectionColor(new Color(100, 200, 255));
        txtId.setOpaque(true);
        txtId.setBackground(new Color(255, 255, 255));
        txtId.setBounds(40, 20, 40, 20);
        txtId.setFont(font);
        panel.add(txtId);

        JButton botaoExcluir = new JButton("Excluir");
        botaoExcluir.setBounds(320, 300, 85, 30);
        botaoExcluir.setFont(font);
        panel.add(botaoExcluir);

        JButton botaoCancelar = new JButton("Cancelar");
        botaoCancelar.setBounds(420, 300, 95, 30);
        botaoExcluir.setFont(font);
        panel.add(botaoCancelar);

        getContentPane().add(panel);

        botaoExcluir.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent event) {
                int id = Integer.parseInt(txtId.getText().trim());

                confirmar(id);
            }
        });

        botaoExcluir.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER)
                {
                    int id = Integer.parseInt(txtId.getText().trim());

                    confirmar(id);
                }
            }
        });

        botaoCancelar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String id = txtId.getText().trim();

                cancelar(id);
            }
        });

        botaoCancelar.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent keyEvent) {
                String id = txtId.getText().trim();

                if (keyEvent.getKeyCode() == KeyEvent.VK_ENTER)
                {
                    cancelar(id);
                }
            }
        });

        setResizable(false);
        setLocationRelativeTo(janelaPai);
        setVisible(true);
    }

    public void confirmar(int id)
    {
        int resposta = JOptionPane.showConfirmDialog(null, "Confirmar exclusão?", "Aviso", JOptionPane.YES_NO_OPTION);

        if (resposta == JOptionPane.YES_OPTION)
        {
            ExcluirDados.excluirDados(id);
            dispose();
        }
        else
        {
            JOptionPane.showMessageDialog(null, "Exclusão cancelada pelo usuário.", "Aviso", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    public void cancelar(String id)
    {
        if (id.isEmpty())
        {
            dispose();
        }
        else
        {
            int resposta = JOptionPane.showConfirmDialog(null, "Operação em andamento, sair?", "Aviso", JOptionPane.YES_NO_OPTION);

            if (resposta == JOptionPane.YES_OPTION)
            {
                dispose();
            }
        }
    }
}
