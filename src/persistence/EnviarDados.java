package persistence;

import view.JanelaCadastrarDados;

import javax.swing.*;
import java.time.LocalDate;
import java.sql.*;

public class EnviarDados extends JanelaCadastrarDados
{
    public EnviarDados(JFrame janelaPai) {
        super(janelaPai);
    }

    public static void enviarDados(int numeroTipoMovimento, LocalDate dataDoMovimento, String tipoDeMovimento, String descricaoMovimento,
                                   Double valorDoMovimento, String formaDePagamento, String banco, String quantidadeDeParcelas,
                                   LocalDate dataDeVencimento, boolean foiDebitado)
    {
        try
        {
            Connection conn = Conectar.conectar();
            String sql = "INSERT INTO movimento(tipo_movimento_id, data_movimento, descricao, valor, forma_pagamento, " +
                    "banco, parcelas, data_vencimento, debitado) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?);";
            String tipoDeMovimentoSql = "INSERT INTO tipo_movimento(nome) VALUES (?);";
            int registrosAfetados, registrosAfetadosSql;

            if(conn != null)
            {
                try(PreparedStatement ps = conn.prepareStatement(sql))
                {
                    ps.setInt(1, numeroTipoMovimento);
                    ps.setObject(2, dataDoMovimento);
                    ps.setString(3, descricaoMovimento);
                    ps.setDouble(4, valorDoMovimento);
                    ps.setString(5, formaDePagamento);
                    ps.setString(6, banco);
                    ps.setString(7, quantidadeDeParcelas);
                    ps.setObject(8, dataDeVencimento);
                    ps.setBoolean(9, foiDebitado);

                    registrosAfetados = ps.executeUpdate();
                }

                try(PreparedStatement preparedStatement = conn.prepareStatement(tipoDeMovimentoSql))
                {
                    preparedStatement.setString(1, tipoDeMovimento);
                    registrosAfetadosSql = preparedStatement.executeUpdate();
                }

                if (registrosAfetados == 1 && registrosAfetadosSql == 1)
                {
                    JOptionPane.showMessageDialog(null, "Dados registrados com sucesso.", "Aviso", JOptionPane.INFORMATION_MESSAGE);
                }
                else
                {
                    JOptionPane.showMessageDialog(null, "Erro ao registrar dados.", "Erro", JOptionPane.ERROR_MESSAGE);
                }
            }
            else
            {
                JOptionPane.showMessageDialog(null, "Não foi possível conectar ao banco de dados", "Aviso", JOptionPane.ERROR_MESSAGE);
            }
        } catch (SQLException | ClassNotFoundException e)
        {
            JOptionPane.showMessageDialog(null, e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }
}