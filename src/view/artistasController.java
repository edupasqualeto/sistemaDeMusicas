package view;

import model.artistasModel;
import repository.artistasRepository;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Scanner;

public class artistasController {

    public void createArtista(Connection con, Scanner input) throws SQLException {
        input.nextLine();

        System.out.println("Insira os seguintes dados para criar um novo Artista:");
        System.out.print("Nome do artista: ");
        String nome = input.nextLine();

        System.out.print("País de origem: ");
        String pais = input.nextLine();

        int tipo = 0;
        do {
            System.out.print("Tipo (1 para artista solo, 2 para banda): ");
            tipo = input.nextInt();
            if (tipo != 1 && tipo != 2) {
                System.out.println("INSIRA UM NÚMERO VÁLIDO!");
            }
        } while (tipo != 1 && tipo != 2);

        input.nextLine();

        String cpf = null;
        String nomeCivil = null;
        String cnpj = null;
        String razaoSocial = null;

        if (tipo == 1) {
            System.out.print("CPF: ");
            cpf = input.nextLine();
            System.out.print("Nome civil: ");
            nomeCivil = input.nextLine();
        } else {
            System.out.print("CNPJ: ");
            cnpj = input.nextLine();
            System.out.print("Razão social: ");
            razaoSocial = input.nextLine();
        }

        artistasModel aM = new artistasModel(nome, pais, tipo, cpf, nomeCivil, cnpj, razaoSocial);
        artistasRepository.create(aM, con);
        System.out.println("Artista criado com sucesso!");
    }

    public void listArtistas(Connection con) throws SQLException {
        ArrayList<artistasModel> lista = artistasRepository.listAll(con);

        System.out.println("\n--- Lista de Artistas ---");
        if (lista.isEmpty()) {
            System.out.println("Nenhum artista cadastrado.");
        } else {
            for (artistasModel a : lista) {
                System.out.print((int) a.getIdArtista() + " | " + a.getNomeArtista() +
                        " | " + a.getPaisOrigem());
                if (a.getTipoArtista() == 1) {
                    System.out.println(" | " + a.getCpf() + " | " + a.getNomeCivil());
                } else {
                    System.out.println(" | " + a.getCnpj() + " | " + a.getRazaoSocial());
                }
            }
        }
        System.out.println("-------------------------\n");
    }

    public void deleteArtista(Connection con, Scanner input) throws SQLException {
        listArtistas(con);
        System.out.print("Informe o ID do artista que deseja remover: ");
        int id = input.nextInt();

        boolean removido = artistasRepository.delete(id, con);
        if (removido) {
            System.out.println("Artista removido com sucesso!");
        } else {
            System.out.println("Nenhum artista encontrado com esse ID.");
        }
    }

}






