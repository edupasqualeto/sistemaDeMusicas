package repository;

import model.certificacoesModel;

import java.sql.*;
import java.util.ArrayList;

public class certificacoesRepository {

    public static void create(certificacoesModel cM, Connection con) throws SQLException {
        String sql = "INSERT INTO certificacao (tipo, entidadeemissora) VALUES (?, ?)";
        PreparedStatement st = con.prepareStatement(sql);
        st.setString(1, cM.getTipo());
        st.setString(2, cM.getEntidadeEmissora());
        st.execute();
        st.close();
    }

    public static ArrayList<certificacoesModel> listAll(Connection con) throws SQLException {
        ArrayList<certificacoesModel> list = new ArrayList<>();
        Statement st = con.createStatement();
        ResultSet result = st.executeQuery("SELECT * FROM certificacao ORDER BY idcertificacao");

        while (result.next()) {
            certificacoesModel cM = new certificacoesModel(
                    result.getString("tipo"),
                    result.getString("entidadeemissora")
            );
            cM.setIdCertificacao(result.getInt("idcertificacao"));
            list.add(cM);
        }
        result.close();
        st.close();
        return list;
    }

    public static boolean delete(int idCertificacao, Connection con) throws SQLException {
        PreparedStatement st = con.prepareStatement("DELETE FROM certificacao WHERE idcertificacao = ?");
        st.setInt(1, idCertificacao);
        int linhas = st.executeUpdate();
        st.close();
        return linhas > 0;
    }
}