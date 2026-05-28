package view;

import model.Despesa;
import model.ValorDoMovimento;
import persistence.Conectar;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;

public class JanelaListarEntreDatas extends JDialog
{
    public JanelaListarEntreDatas(JFrame janelaPai, LocalDate primeiraData, LocalDate segundaData)
    {
        super(janelaPai, "Lista de Intervalo Entre Datas", ModalityType.APPLICATION_MODAL);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JButton botaoSair = new JButton("Sair");
        botaoSair.setFont(new Font("Arial", Font.PLAIN, 14));
        botaoSair.addActionListener(e ->dispose());

        try(Connection conn = Conectar.conectar())
        {
            String sql = """
                    SELECT movimento.id, tipo_movimento.nome AS tipo_movimento, movimento.data_movimento, movimento.descricao, movimento.valor,\s
                    movimento.forma_pagamento, movimento.banco, movimento.parcelas, movimento.data_vencimento, movimento.debitado\s
                    FROM movimento INNER JOIN tipo_movimento ON movimento.tipo_movimento_id = tipo_movimento.id WHERE movimento.data_movimento BETWEEN ? AND ?""";

            try(PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setObject(1, primeiraData);
                ps.setObject(2, segundaData);

                ArrayList<Despesa> despesaList = new ArrayList<>();

                DefaultTableModel model = new DefaultTableModel(new Object[]{"Id", "Data de movimento", "Tipo", "Descrição", "Valor", "Forma de pagamento",
                        "Banco", "Parcelas", "Data de vencimento", "Debitado?"}, 0);

                try (ResultSet resultSet = ps.executeQuery()) {
                    while (resultSet.next()) {
                        Despesa despesa = new Despesa();

                        double valorConvertido = resultSet.getDouble("valor");
                        ValorDoMovimento valorDoMovimento = new ValorDoMovimento(valorConvertido);

                        despesa.setId(resultSet.getInt("id"));
                        despesa.setTipoDeMovimento(resultSet.getString("tipo_movimento"));
                        despesa.setDataDoMovimento(resultSet.getObject("data_movimento", LocalDate.class));
                        despesa.setDescricaoDoMovimento(resultSet.getString("descricao"));
                        despesa.setValorDoMovimento(valorDoMovimento);
                        despesa.setFormaDePagamento(resultSet.getString("forma_pagamento"));
                        despesa.setBanco(resultSet.getString("banco"));
                        despesa.setQuantidadeDeParcelas(resultSet.getString("parcelas"));
                        despesa.setDataDeVencimento(resultSet.getObject("data_vencimento", LocalDate.class));
                        despesa.setFoiDebitado(resultSet.getBoolean("debitado"));
                        despesaList.add(despesa);
                    }

                    model.setRowCount(0);

                    for (Despesa i : despesaList) {
                        model.addRow(new Object[]{i.getId(), i.getDataDoMovimento(), i.getTipoDeMovimento(), i.getDescricaoDoMovimento(),
                                i.getValorDoMovimento().valorDoMovimento(), i.getFormaDePagamento(), i.getBanco(), i.getQuantidadeDeParcelas(), i.getDataDeVencimento(),
                                i.isFoiDebitado()});
                    }
                }

                JTable table = new JTable(model);
                table.setFillsViewportHeight(true);
                table.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);

                JScrollPane scrollPane = new JScrollPane(table);

                JPanel container = new JPanel();

                container.setLayout(new BorderLayout());
                container.add(scrollPane, BorderLayout.CENTER);

                getContentPane().add(container);

                JPanel painelBotoes = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 10));
                painelBotoes.add(botaoSair);
                getContentPane().add(painelBotoes, BorderLayout.SOUTH);

                //pack();

                setSize(1280, 768);
                setResizable(false);
                setLocationRelativeTo(janelaPai);
                setVisible(true);
            }

        } catch (SQLException | ClassNotFoundException e)
        {
            JOptionPane.showMessageDialog(janelaPai, e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }
}
