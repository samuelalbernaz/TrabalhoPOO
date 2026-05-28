package view;

import model.ValorDoMovimento;
import persistence.AlterarDados;
import utils.ConverteData;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.time.LocalDate;

public class JanelaAlterarDados extends JDialog
{
    public JanelaAlterarDados(JFrame janelaPai)
    {
        super(janelaPai, "Alterar Dados", ModalityType.APPLICATION_MODAL);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        JPanel panel = new JPanel();

        panel.setPreferredSize(new Dimension(550, 400));
        panel.setBackground(new Color(230, 242, 255));
        panel.setLayout(null);

        Font font = new Font("Arial", Font.PLAIN, 14);

        JLabel labelId = new JLabel("Id:");
        labelId.setBounds(10, 10, 30, 20);
        labelId.setFont(font);
        panel.add(labelId);

        JTextField txtId = new JTextField();
        txtId.setBounds(35, 10, 30, 20);
        txtId.setOpaque(true);
        txtId.setFont(font);
        txtId.setBackground(new Color(255, 255, 255));
        txtId.setSelectionColor(new Color(100, 200, 255));
        panel.add(txtId);

        JLabel labelDataDoMovimento = new JLabel("Data do Movimento:");
        labelDataDoMovimento.setFont(font);
        labelDataDoMovimento.setBounds(10, 35, 135, 20);
        panel.add(labelDataDoMovimento);

        JTextField txtDataDoMovimento = new JTextField();
        txtDataDoMovimento.setSelectionColor(new Color(100, 200, 255));
        txtDataDoMovimento.setOpaque(true);
        txtDataDoMovimento.setBackground(new Color(255, 255, 255));
        txtDataDoMovimento.setBounds(155, 35, 100, 20);
        txtDataDoMovimento.setFont(font);
        panel.add(txtDataDoMovimento);

        JLabel labelTipoDeMovimento = new JLabel("Tipo de Movimento:");
        labelTipoDeMovimento.setFont(font);
        labelTipoDeMovimento.setBounds(10, 65, 135, 20);
        panel.add(labelTipoDeMovimento);

        String[] tipo = {String.valueOf(TipoMovi.PLANO_SAUDE), String.valueOf(TipoMovi.SALAO), String.valueOf(TipoMovi.ENERGIA_ELETRICA),
                String.valueOf(TipoMovi.GAS_COZINHA), String.valueOf(TipoMovi.CELULAR), String.valueOf(TipoMovi.COMPANHIA_AGUA)};
        JComboBox<String> jComboBox = new JComboBox<>(tipo);
        jComboBox.setSelectedIndex(-1);
        jComboBox.setBounds(155, 65, 130, 20);
        panel.add(jComboBox);

        JLabel labelDescricaoDoMovimento = new JLabel("Descrição do Movimento:");
        labelDescricaoDoMovimento.setFont(font);
        labelDescricaoDoMovimento.setBounds(10, 100, 200, 20);
        panel.add(labelDescricaoDoMovimento);

        JTextField txtDescricaoDoMovimento = new JTextField();
        txtDescricaoDoMovimento.setSelectionColor(new Color(100, 200, 255));
        txtDescricaoDoMovimento.setFont(font);
        txtDescricaoDoMovimento.setOpaque(true);
        txtDescricaoDoMovimento.setBackground(new Color(255, 255, 255));
        txtDescricaoDoMovimento.setBounds(190, 100, 150, 20);
        panel.add(txtDescricaoDoMovimento);

        JLabel labelValorDoMovimento = new JLabel("Valor do Movimento:");
        labelValorDoMovimento.setFont(font);
        labelValorDoMovimento.setBounds(10, 140, 145, 20);
        panel.add(labelValorDoMovimento);

        JTextField txtValorDoMovimento = new JTextField();
        txtValorDoMovimento.setSelectionColor(new Color(100, 200, 255));
        txtValorDoMovimento.setFont(font);
        txtValorDoMovimento.setOpaque(true);
        txtValorDoMovimento.setBackground(new Color(255, 255, 255));
        txtValorDoMovimento.setBounds(160, 140, 100, 20);
        panel.add(txtValorDoMovimento);

        JLabel labelFormaDePagamento = new JLabel("Forma de Pagamento:");
        labelFormaDePagamento.setFont(font);
        labelFormaDePagamento.setBounds(10, 180, 165, 20);
        panel.add(labelFormaDePagamento);

        String[] tipos = {String.valueOf(FormaPagamento.DINHEIRO), String.valueOf(FormaPagamento.CARTAO), String.valueOf(FormaPagamento.PIX)};
        JComboBox<String> comboBox = new JComboBox<>(tipos);
        comboBox.setSelectedIndex(-1);
        comboBox.setBounds(170, 180, 90, 20);
        panel.add(comboBox);

        JLabel labelQuantidadeDeParcelas = new JLabel("Quantidade de Parcelas:");
        labelQuantidadeDeParcelas.setFont(font);
        labelQuantidadeDeParcelas.setBounds(10, 220, 165, 20);
        panel.add(labelQuantidadeDeParcelas);

        JTextField txtQuantidadeDeParcelas = new JTextField();
        txtQuantidadeDeParcelas.setSelectionColor(new Color(100, 200, 255));
        txtQuantidadeDeParcelas.setFont(font);
        txtQuantidadeDeParcelas.setBackground(new Color(255, 255, 255));
        txtQuantidadeDeParcelas.setBounds(185, 220, 30, 20);
        panel.add(txtQuantidadeDeParcelas);

        JLabel labelDataDeVencimento = new JLabel("Data de Vencimento:");
        labelDataDeVencimento.setFont(font);
        labelDataDeVencimento.setBounds(10, 260, 160, 20);
        panel.add(labelDataDeVencimento);

        JTextField txtDataDeVencimento = new JTextField();
        txtDataDeVencimento.setSelectionColor(new Color(100, 200, 255));
        txtDataDeVencimento.setFont(font);
        txtDataDeVencimento.setBackground(new Color(255, 255, 255));
        txtDataDeVencimento.setBounds(160, 260, 160, 20);
        panel.add(txtDataDeVencimento);

        JLabel labelDebitado = new JLabel("Foi debitado?");
        labelDebitado.setFont(font);
        labelDebitado.setBounds(10, 300, 90, 20);
        panel.add(labelDebitado);

        JTextField txtDebitado = new JTextField();
        txtDebitado.setSelectionColor(new Color(100, 200, 255));
        txtDebitado.setFont(font);
        txtDebitado.setOpaque(true);
        txtDebitado.setBackground(new Color(255, 255, 255));
        txtDebitado.setBounds(110, 300, 30, 20);
        panel.add(txtDebitado);

        JButton botaoAlterar = new JButton("Alterar");
        botaoAlterar.setBounds(320, 350, 85, 30);
        botaoAlterar.setFont(font);
        panel.add(botaoAlterar);

        JButton botaoCancelar = new JButton("Cancelar");
        botaoCancelar.setBounds(425, 350, 95, 30);
        botaoCancelar.setFont(font);
        panel.add(botaoCancelar);

        botaoAlterar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String formaDePagamento = (String)comboBox.getSelectedItem(), dataDoMovimento = txtDataDoMovimento.getText().trim(),
                        tipoDeMovimento = (String) jComboBox.getSelectedItem(), descricaoMovimento = txtDescricaoDoMovimento.getText().trim(),
                        valorDoMovimento = txtValorDoMovimento.getText().trim(), quantidadeDeParcelas = txtQuantidadeDeParcelas.getText().trim(),
                        dataDeVencimento = txtDataDeVencimento.getText().trim(), foiDebitado = txtDebitado.getText().trim();
                int id = Integer.parseInt(txtId.getText().trim());

                alterar(formaDePagamento, dataDoMovimento, tipoDeMovimento, descricaoMovimento, valorDoMovimento, quantidadeDeParcelas, dataDeVencimento,
                        foiDebitado, id);
            }
        });

        botaoAlterar.addKeyListener(new KeyAdapter() {
           @Override
           public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER)
                {
                    String formaDePagamento = (String)comboBox.getSelectedItem(), dataDoMovimento = txtDataDoMovimento.getText().trim(),
                            tipoDeMovimento = (String) jComboBox.getSelectedItem(), descricaoMovimento = txtDescricaoDoMovimento.getText().trim(),
                            valorDoMovimento = txtValorDoMovimento.getText().trim(), quantidadeDeParcelas = txtQuantidadeDeParcelas.getText().trim(),
                            dataDeVencimento = txtDataDeVencimento.getText().trim(), foiDebitado = txtDebitado.getText().trim();
                    int id = Integer.parseInt(txtId.getText().trim());

                    alterar(formaDePagamento, dataDoMovimento, tipoDeMovimento, descricaoMovimento, valorDoMovimento, quantidadeDeParcelas, dataDeVencimento,
                            foiDebitado, id);
                }
           }
        });

        botaoCancelar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
            }
        });

        botaoCancelar.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER)
                {
                    dispose();
                }
            }
        });

        getContentPane().add(panel);

        setResizable(false);
        pack();
        setLocationRelativeTo(janelaPai);
        setVisible(true);
    }

    public void alterar(String formaDePagamento, String dataDoMovimento, String tipoDeMovimento, String descricaoMovimento,
                          String valorDoMovimento, String quantidadeDeParcelas, String dataDeVencimento, String foiDebitado, int id)
    {
        Double valorDoMovimentoValidado = 0.0;
        String banco;
        boolean foiDebitadoConvertido = foiDebitado.equals("1");
        int numeroTipoMovimento = 0;

        if (tipoDeMovimento == null) {
            tipoDeMovimento = "";
        }

        numeroTipoMovimento = switch (tipoDeMovimento) {
            case "PLANO_SAUDE" -> 1;
            case "SALAO" -> 2;
            case "ENERGIA_ELETRICA" -> 3;
            case "GAS_COZINHA" -> 4;
            case "CELULAR" -> 5;
            case "COMPANHIA_AGUA" -> 6;
            default -> numeroTipoMovimento;
        };
        try {
            Double valorDoMovimentoConvertido = Double.valueOf(valorDoMovimento);
            ValorDoMovimento validarValor = new ValorDoMovimento(valorDoMovimentoConvertido);
            valorDoMovimentoValidado = validarValor.valorDoMovimento();
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(null, "Valor do movimento inválido", "Aviso", JOptionPane.ERROR_MESSAGE);
        }

        if (dataDoMovimento.isEmpty() || tipoDeMovimento.isEmpty() || descricaoMovimento.isEmpty() || valorDoMovimentoValidado.equals(0.0) ||
                formaDePagamento.isEmpty() || quantidadeDeParcelas.isEmpty() || dataDeVencimento.isEmpty() || foiDebitado.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Nenhum campo deve estar vazio.", "Aviso", JOptionPane.WARNING_MESSAGE);
        } else {
            LocalDate dataDoMovimentoConvertida = ConverteData.converterData(dataDoMovimento),
                    dataDeVencimentoConvertida = ConverteData.converterData(dataDeVencimento);

            if (formaDePagamento.equals("CARTAO") || formaDePagamento.equals("PIX")) {
                banco = JOptionPane.showInputDialog(null, "Instituição financeira:", "Banco", JOptionPane.PLAIN_MESSAGE);
            } else {
                banco = "Pago em dinheiro";
            }

            AlterarDados.alterarDados(numeroTipoMovimento, dataDoMovimentoConvertida, descricaoMovimento, valorDoMovimentoValidado,
                    formaDePagamento, banco, quantidadeDeParcelas, dataDeVencimentoConvertida, foiDebitadoConvertido, id);

            dispose();
        }
    }
}
