package repository;

import model.musicasModel;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class musicasRepository {

    public static void create(musicasModel mM, Connection con) throws SQLException {
        String sql = "INSERT INTO musica (isrc, titulo, duracao, idioma, explicito) VALUES (?, ?, ?, ?, ?)";
        PreparedStatement st = con.prepareStatement(sql);
        st.setString(1, mM.getIsrc());
        st.setString(2, mM.getTitulo());
        st.setInt(3, mM.getDuracao());
        st.setString(4, mM.getIdioma());
        st.setBoolean(5, mM.isExplicito());
        st.execute();
        st.close();
    }

    public static ArrayList<musicasModel> listAll(Connection con) throws SQLException {
        ArrayList<musicasModel> list = new ArrayList<>();
        Statement st = con.createStatement();
        ResultSet result = st.executeQuery("SELECT * FROM musica ORDER BY titulo");

        while (result.next()) {
            musicasModel mM = new musicasModel(
                    result.getString("isrc"),
                    result.getString("titulo"),
                    result.getInt("duracao"),
                    result.getString("idioma"),
                    result.getBoolean("explicito")
            );
            list.add(mM);
        }
        result.close();
        st.close();
        return list;
    }

    public static boolean delete(String isrc, Connection con) throws SQLException {
        PreparedStatement st = con.prepareStatement("DELETE FROM musica WHERE isrc = ?");
        st.setString(1, isrc);
        int linhas = st.executeUpdate();
        st.close();
        return linhas > 0;
    }

    public static ArrayList<musicasModel> listAllWithLancamento(Connection con, int id) throws SQLException {
        ArrayList<musicasModel> list = new ArrayList<>();
        String sql = "SELECT m.* FROM lancamento l " +
                "JOIN pertence p ON l.idlancamento = p.idlancamento " +
                "JOIN musica m ON m.isrc = p.isrc " +
                "WHERE l.idlancamento = ? ORDER BY p.numerofaixa";
        PreparedStatement st = con.prepareStatement(sql);
        st.setInt(1, id);
        ResultSet result = st.executeQuery();

        while (result.next()) {
            musicasModel mM = new musicasModel(
                    result.getString("isrc"),
                    result.getString("titulo"),
                    result.getInt("duracao"),
                    result.getString("idioma"),
                    result.getBoolean("explicito")
            );
            list.add(mM);
        }
        result.close();
        st.close();
        return list;
    }

    public static ArrayList<String> listAllParticipantesMusicasMaisCertificadas(Connection con, String tipo) throws SQLException {
        ArrayList<String> list = new ArrayList<>();
        String sql = "SELECT a.nomeartista, p.papel, m.titulo " +
                "FROM artista a " +
                "JOIN participacao p ON a.idartista = p.idartista " +
                "JOIN musica m ON p.isrc = m.isrc " +
                "WHERE m.isrc IN ( " +
                "    SELECT h.isrc FROM honraria h " +
                "    JOIN certificacao c ON h.idcertificacao = c.idcertificacao " +
                "    WHERE c.tipo = ? " +
                "    GROUP BY h.isrc " +
                "    HAVING COUNT(*) >= ALL ( " +
                "        SELECT COUNT(*) FROM honraria h2 " +
                "        JOIN certificacao c2 ON h2.idcertificacao = c2.idcertificacao " +
                "        WHERE c2.tipo = ? " +
                "        GROUP BY h2.isrc " +
                "    ) " +
                ")";

        PreparedStatement st = con.prepareStatement(sql);
        st.setString(1, tipo);
        st.setString(2, tipo);
        ResultSet result = st.executeQuery();

        while (result.next()) {
            String linha = "Artista: " + result.getString("nomeartista") +
                    " | Papel: " + result.getString("papel") +
                    " | Música: " + result.getString("titulo");
            list.add(linha);
        }
        result.close();
        st.close();
        return list;
    }

}