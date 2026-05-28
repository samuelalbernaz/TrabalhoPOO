package persistence;

import view.JanelaExcluirDados;

import javax.swing.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class ExcluirDados extends JanelaExcluirDados
{
    public ExcluirDados(JFrame janelaPai)
    {
        super(janelaPai);
    }

    public static void excluirDados(int id)
    {
        try{
            Connection conn = Conectar.conectar();
            String sql = "DELETE FROM movimento WHERE id = (?)";
            int registroAfetado;

            if (conn != null)
            {
                try(PreparedStatement ps = conn.prepareStatement(sql))
                {
                    ps.setInt(1, id);
                    registroAfetado = ps.executeUpdate();
                }

                if (registroAfetado == 1)
                {
                    JOptionPane.showMessageDialog(null, "Exclusão realizada com sucesso. Registros afetados:" + registroAfetado, "Aviso",
                            JOptionPane.INFORMATION_MESSAGE);
                }
                else
                {
                    JOptionPane.showMessageDialog(null, "Erro ao excluir, dados inexistentes.", "Erro", JOptionPane.ERROR_MESSAGE);
                }
            }
            else
            {
                JOptionPane.showMessageDialog(null, "Erro ao conectar ao banco de dados.", "Erro", JOptionPane.ERROR_MESSAGE);
            }

        } catch (SQLException | ClassNotFoundException e)
        {
            JOptionPane.showMessageDialog(null, e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }
}
