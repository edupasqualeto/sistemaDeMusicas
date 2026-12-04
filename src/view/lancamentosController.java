package view;

import model.lancamentosModel;
import repository.lancamentosRepository;
import repository.artistasRepository;

import java.sql.Connection;
import java.sql.Date;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Scanner;

public class lancamentosController {

    public void createLancamento(Connection con, Scanner input) throws SQLException {
        input.nextLine();

        System.out.println("Insira os dados para criar um novo Lançamento:");
        System.out.print("Título: ");
        String titulo = input.nextLine();

        System.out.print("Data de lançamento (AAAA-MM-DD): ");
        Date dataLancamento = Date.valueOf(input.nextLine());

        System.out.print("Gênero musical: ");
        String genero = input.nextLine();

        System.out.print("URL da capa: ");
        String capaUrl = input.nextLine();

        int tipo = 0;
        do {
            System.out.print("Tipo (1: Álbum, 2: Single, 3: EP): ");
            tipo = input.nextInt();
            if (tipo < 1 || tipo > 3) {
                System.out.println("INSIRA UM NÚMERO VÁLIDO!");
            }
        } while (tipo < 1 || tipo > 3);

        input.nextLine();

        String tipoAlbum = null;
        String conceito = null;
        String versao = null;

        if (tipo == 1) {
            System.out.print("Tipo do álbum (ex: Estúdio, Ao Vivo): ");
            tipoAlbum = input.nextLine();
        } else if (tipo == 2) {
            System.out.print("Conceito visual/temático: ");
            conceito = input.nextLine();
        } else {
            System.out.print("Versão do EP: ");
            versao = input.nextLine();
        }

        lancamentosModel lM = new lancamentosModel(titulo, dataLancamento, genero, capaUrl, tipo, tipoAlbum, conceito, versao);
        lancamentosRepository.create(lM, con);
        System.out.println("Lançamento criado com sucesso!");
    }

    public void listLancamentos(Connection con) throws SQLException {
        ArrayList<lancamentosModel> lista = lancamentosRepository.listAll(con);

        System.out.println("\n--- Lista de Lançamentos ---");
        if (lista.isEmpty()) {
            System.out.println("Nenhum lançamento cadastrado.");
        } else {
            for (lancamentosModel l : lista) {
                System.out.print(l.getIdLancamento() + " | " + l.getTitulo()
                        + " | Data: " + l.getDataLancamento() + " | Gênero: " + l.getGenero());
                if (l.getTipoLancamento() == 1) {
                    System.out.println(" | Álbum (" + l.getTipoAlbum() + ")");
                } else if (l.getTipoLancamento() == 2) {
                    System.out.println(" | Single (" + l.getConceito() + ")");
                } else {
                    System.out.println(" | EP (" + l.getVersao() + ")");
                }
            }
        }
        System.out.println("----------------------------\n");
    }

    public void deleteLancamento(Connection con, Scanner input) throws SQLException {
        listLancamentos(con);
        System.out.print("Informe o ID do lançamento que deseja remover: ");
        int id = input.nextInt();

        if (lancamentosRepository.delete(id, con)) {
            System.out.println("Lançamento removido com sucesso!");
        } else {
            System.out.println("Nenhum lançamento encontrado com esse ID.");
        }
    }

    public void listLancamentosPorArtista(Connection con, Scanner input) throws SQLException {
        new artistasController().listArtistas(con);
        System.out.print("Informe o ID do artista que deseja listar os lançamentos: ");
        int id = input.nextInt();

        ArrayList<lancamentosModel> lista = lancamentosRepository.listAllWithArtista(con, id);

        System.out.println("\n--- Lançamentos do Artista ---");
        if (lista.isEmpty()) {
            System.out.println("Nenhum lançamento encontrado para este artista.");
        } else {
            for (lancamentosModel l : lista) {
                System.out.print(l.getIdLancamento() + " | " + l.getTitulo()
                        + " | Data: " + l.getDataLancamento() + " | Gênero: " + l.getGenero());
                if (l.getTipoLancamento() == 1) {
                    System.out.println(" | Álbum (" + l.getTipoAlbum() + ")");
                } else if (l.getTipoLancamento() == 2) {
                    System.out.println(" | Single (" + l.getConceito() + ")");
                } else {
                    System.out.println(" | EP (" + l.getVersao() + ")");
                }
            }
        }
        System.out.println("------------------------------\n");
    }
}