package repository;

import model.*;

import java.sql.*;
import java.util.ArrayList;


public class artistasRepository {
    public static void create(artistasModel aM, Connection con) throws SQLException {
        PreparedStatement st;
        st = con.prepareStatement("INSERT INTO artista (nomeartista, paisorigem," +
                "tipoartista, cpf, nomecivil, cnpj, razaosocial) "
                + "VALUES (?,?,?,?,?,?,?)");
        st.setString(1, aM.getNomeArtista());
        st.setString(2, aM.getPaisOrigem());
        st.setInt(3, aM.getTipoArtista());
        st.setString(4, aM.getCpf());
        st.setString(5, aM.getNomeCivil());
        st.setString(6, aM.getCnpj());
        st.setString(7, aM.getRazaoSocial());
        st.execute();
        st.close();
    }

    public static ArrayList<artistasModel> listAll(Connection con) throws SQLException {
        ArrayList<artistasModel> list = new ArrayList<>();
        Statement st = con.createStatement();
        String sql = "SELECT * FROM artista ORDER BY idartista";
        ResultSet result = st.executeQuery(sql);

        while (result.next()) {
            artistasModel aM = new artistasModel(
                    result.getString(2),
                    result.getString(3),
                    result.getInt(4),
                    result.getString(5),
                    result.getString(6),
                    result.getString(7),
                    result.getString(8)
            );
            aM.setIdArtista(result.getInt(1));
            list.add(aM);
        }

        result.close();
        st.close();

        return list;
    }

    public static boolean delete(int idArtista, Connection con) throws SQLException {
        String sql = "DELETE FROM artista WHERE idartista = ?";
        PreparedStatement st = con.prepareStatement(sql);
        st.setInt(1, idArtista);
        int linhasAfetadas = st.executeUpdate();
        st.close();
        return linhasAfetadas > 0;
    }

}
