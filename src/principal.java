import database.Conexao;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.Scanner;

public class principal {
    private static final Scanner input = new Scanner(System.in);

    public static void main(String[] args) throws SQLException {
        Conexao c = new Conexao();
        Connection con = c.getConnection();
        int op = 0;
        do{
            op = menu();
            try {
                switch (op) {
                    case 1:
                        break;
                    case 2:
                        break;
                    case 3:
                        break;
                    case 4:
                        break;
                    case 5:
                        break;
                }
            }catch(SQLException ex) {
                //ex.printStackTrace();
                System.out.println(ex.getMessage());
                continue;
            }
        } while(op>0 && op<6);
        con.close();
    }

    private static int menu() {
        System.out.println("-------------- Blogmusik ----------------");
        System.out.println("Informe o número da opção que deseja executar:");
        System.out.println("1 - Inserir um novo artista");
        System.out.println("2 - Inserir um novo lançamento");
        System.out.println("3 - Inserir uma nova plataforma de streaming");
        System.out.println("4 - Inserir uma nova música");
        System.out.println("5 - Inserir uma nova certificação");
        System.out.println("6 - Remover um artista");
        System.out.println("7 - Remover um lançamento");
        System.out.println("8 - Remover uma plataforma de streaming");
        System.out.println("9 - Remover uma música");
        System.out.println("10 - Remover uma certificação");
        System.out.println("11 - Exibir todos os artistas");
        System.out.println("12 - Exibir todos os lançamentos");
        System.out.println("13 - Exibir todos os lançamentos de um artista");
        System.out.println("14 - Exibir todas as músicas");
        System.out.println("15 - Exibir todas as músicas pertencentes a um lançamento");
        System.out.println("16 - Exibir todas as plataformas de streaming");
        System.out.println("17 - Exibir todas as certificações");
        System.out.println("18 - Exibir os participantes das músicas que têm a maior quantidade de certificações");
        System.out.println("Digite qualquer outro valor para sair");
        System.out.print("Sua opção: ");
        return input.nextInt();
    }
}
