package persistence;

import view.JanelaCadastrarDados;

import javax.swing.*;
import java.time.LocalDate;
import java.sql.*;

public class AlterarDados extends JanelaCadastrarDados
{
    public AlterarDados(JFrame janelaPai) {
        super(janelaPai);
    }

    public static void alterarDados(int numeroTipoMovimento, LocalDate dataDoMovimento, String descricaoMovimento,
                                    Double valorDoMovimento, String formaDePagamento, String banco, String quantidadeDeParcelas,
                                    LocalDate dataDeVencimento, boolean foiDebitado, int id)
    {
        try(Connection conn = Conectar.conectar())
        {
            String sql = "UPDATE movimento SET tipo_movimento_id = ?, data_movimento = ?, descricao = ?, valor = ?, forma_pagamento = ?, " +
                    "banco = ?, parcelas = ?, data_vencimento = ?, debitado = ? WHERE id = ?";
            int registrosAfetados;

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
                    ps.setInt(10, id);

                    registrosAfetados = ps.executeUpdate();
                }

                if (registrosAfetados == 1)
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