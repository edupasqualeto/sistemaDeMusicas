package repository;

import model.lancamentosModel;

import java.sql.*;
import java.util.ArrayList;

public class lancamentosRepository {

    public static void create(lancamentosModel lM, Connection con) throws SQLException {
        String sql = "INSERT INTO lancamento (titulo, datalancamento, genero, capaurl, tipolancamento, tipoalbum, conceito, versao) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        PreparedStatement st = con.prepareStatement(sql);
        st.setString(1, lM.getTitulo());
        st.setDate(2, lM.getDataLancamento());
        st.setString(3, lM.getGenero());
        st.setString(4, lM.getCapaUrl());
        st.setInt(5, lM.getTipoLancamento());
        st.setString(6, lM.getTipoAlbum());
        st.setString(7, lM.getConceito());
        st.setString(8, lM.getVersao());
        st.execute();
        st.close();
    }

    public static ArrayList<lancamentosModel> listAll(Connection con) throws SQLException {
        ArrayList<lancamentosModel> list = new ArrayList<>();
        Statement st = con.createStatement();
        ResultSet result = st.executeQuery("SELECT * FROM lancamento ORDER BY idlancamento");

        while (result.next()) {
            lancamentosModel lM = new lancamentosModel(
                    result.getString("titulo"),
                    result.getDate("datalancamento"),
                    result.getString("genero"),
                    result.getString("capaurl"),
                    result.getInt("tipolancamento"),
                    result.getString("tipoalbum"),
                    result.getString("conceito"),
                    result.getString("versao")
            );
            lM.setIdLancamento(result.getInt("idlancamento"));
            list.add(lM);
        }
        result.close();
        st.close();
        return list;
    }

    public static boolean delete(int idLancamento, Connection con) throws SQLException {
        PreparedStatement st = con.prepareStatement("DELETE FROM lancamento WHERE idlancamento = ?");
        st.setInt(1, idLancamento);
        int linhas = st.executeUpdate();
        st.close();
        return linhas > 0;
    }

    public static ArrayList<lancamentosModel> listAllWithArtista(Connection con, int id) throws SQLException {
        ArrayList<lancamentosModel> list = new ArrayList<>();
        String sql = "SELECT l.* FROM artista a " +
                "JOIN produz p ON a.idartista = p.idartista " +
                "JOIN lancamento l ON l.idlancamento = p.idlancamento " +
                "WHERE a.idartista = ? ORDER BY l.datalancamento";
        PreparedStatement st = con.prepareStatement(sql);
        st.setInt(1, id);
        ResultSet result = st.executeQuery();

        while (result.next()) {
            lancamentosModel lM = new lancamentosModel(
                    result.getString("titulo"),
                    result.getDate("datalancamento"),
                    result.getString("genero"),
                    result.getString("capaurl"),
                    result.getInt("tipolancamento"),
                    result.getString("tipoalbum"),
                    result.getString("conceito"),
                    result.getString("versao")
            );
            lM.setIdLancamento(result.getInt("idlancamento"));
            list.add(lM);
        }
        result.close();
        st.close();
        return list;
    }
}