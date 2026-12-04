package view;

import model.musicasModel;
import repository.musicasRepository;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Scanner;

public class musicasController {

    public void createMusica(Connection con, Scanner input) throws SQLException {
        input.nextLine();

        System.out.println("Insira os dados para criar uma nova Música:");
        System.out.print("Código ISRC (máx. 12 caracteres): ");
        String isrc = input.nextLine();

        System.out.print("Título da música: ");
        String titulo = input.nextLine();

        System.out.print("Duração (em segundos): ");
        int duracao = input.nextInt();
        input.nextLine();

        System.out.print("Idioma: ");
        String idioma = input.nextLine();

        System.out.print("Conteúdo explícito? (true para Sim / false para Não): ");
        boolean explicito = input.nextBoolean();

        musicasModel mM = new musicasModel(isrc, titulo, duracao, idioma, explicito);
        musicasRepository.create(mM, con);
        System.out.println("Música criada com sucesso!");
    }

    public void listMusicas(Connection con) throws SQLException {
        ArrayList<musicasModel> lista = musicasRepository.listAll(con);

        System.out.println("\n--- Lista de Músicas ---");
        if (lista.isEmpty()) {
            System.out.println("Nenhuma música cadastrada.");
        } else {
            for (musicasModel m : lista) {
                System.out.println("ISRC: " + m.getIsrc() + " | " + m.getTitulo()
                        + " | Duração: " + m.getDuracao() + "s | Idioma: " + m.getIdioma()
                        + " | Explícito: " + (m.isExplicito() ? "Sim" : "Não"));
            }
        }
        System.out.println("------------------------\n");
    }

    public void deleteMusica(Connection con, Scanner input) throws SQLException {
        listMusicas(con);
        input.nextLine();
        System.out.print("Informe o ISRC da música que deseja remover: ");
        String isrc = input.nextLine();

        if (musicasRepository.delete(isrc, con)) {
            System.out.println("Música removida com sucesso!");
        } else {
            System.out.println("Nenhuma música encontrada com esse ISRC.");
        }
    }

    public void listMusicasPorLancamento(Connection con, Scanner input) throws SQLException {
        new lancamentosController().listLancamentos(con);
        System.out.print("Informe o ID do lançamento que deseja listar as músicas: ");
        int id = input.nextInt();

        ArrayList<musicasModel> lista = musicasRepository.listAllWithLancamento(con, id);

        System.out.println("\n--- Músicas do Lançamento ---");
        if (lista.isEmpty()) {
            System.out.println("Nenhuma música encontrada para este lançamento.");
        } else {
            for (musicasModel m : lista) {
                System.out.println("ISRC: " + m.getIsrc() + " | " + m.getTitulo()
                        + " | Duração: " + m.getDuracao() + "s | Idioma: " + m.getIdioma()
                        + " | Explícito: " + (m.isExplicito() ? "Sim" : "Não"));
            }
        }
        System.out.println("-----------------------------\n");
    }

    public void listParticipantesMusicasMaisCertificadas(Connection con, Scanner input) throws SQLException {
        new certificacoesController().listCertificacoes(con);
        input.nextLine();

        System.out.print("Informe o tipo da certificação que deseja conhecer: ");
        String tipo = input.nextLine();

        ArrayList<String> lista = musicasRepository.listAllParticipantesMusicasMaisCertificadas(con, tipo);

        System.out.println("\n--- Participantes das Músicas com Mais Certificações (" + tipo + ") ---");
        if (lista.isEmpty()) {
            System.out.println("Nenhum participante encontrado para este tipo de certificação.");
        } else {
            for (String item : lista) {
                System.out.println(item);
            }
        }
        System.out.println("--------------------------------------------------------------------\n");
    }

}