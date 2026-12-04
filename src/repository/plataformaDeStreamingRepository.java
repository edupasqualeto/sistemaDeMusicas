package repository;

import model.plataformaDeStreamingModel;

import java.sql.*;
import java.util.ArrayList;

public class plataformaDeStreamingRepository {

    public static void create(plataformaDeStreamingModel pM, Connection con) throws SQLException {
        String sql = "INSERT INTO plataformastreaming (nome, siteoficial) VALUES (?, ?)";
        PreparedStatement st = con.prepareStatement(sql);
        st.setString(1, pM.getNome());
        st.setString(2, pM.getSiteOficial());
        st.execute();
        st.close();
    }

    public static ArrayList<plataformaDeStreamingModel> listAll(Connection con) throws SQLException {
        ArrayList<plataformaDeStreamingModel> list = new ArrayList<>();
        Statement st = con.createStatement();
        ResultSet result = st.executeQuery("SELECT * FROM plataformastreaming ORDER BY idstreaming");

        while (result.next()) {
            plataformaDeStreamingModel pM = new plataformaDeStreamingModel(
                    result.getString("nome"),
                    result.getString("siteoficial")
            );
            pM.setIdStreaming(result.getInt("idstreaming"));
            list.add(pM);
        }
        result.close();
        st.close();
        return list;
    }

    public static boolean delete(int idStreaming, Connection con) throws SQLException {
        PreparedStatement st = con.prepareStatement("DELETE FROM plataformastreaming WHERE idstreaming = ?");
        st.setInt(1, idStreaming);
        int linhas = st.executeUpdate();
        st.close();
        return linhas > 0;
    }
}