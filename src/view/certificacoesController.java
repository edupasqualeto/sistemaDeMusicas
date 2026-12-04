package view;

import model.certificacoesModel;
import repository.certificacoesRepository;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Scanner;

public class certificacoesController {

    public void createCertificacao(Connection con, Scanner input) throws SQLException {
        input.nextLine();

        System.out.println("Insira os dados para criar uma nova Certificação:");
        System.out.print("Tipo (ex: Ouro, Platina, Diamante): ");
        String tipo = input.nextLine();

        System.out.print("Entidade emissora (ex: Pro-Música Brasil, RIAA): ");
        String entidade = input.nextLine();

        certificacoesModel cM = new certificacoesModel(tipo, entidade);
        certificacoesRepository.create(cM, con);
        System.out.println("Certificação criada com sucesso!");
    }

    public void listCertificacoes(Connection con) throws SQLException {
        ArrayList<certificacoesModel> lista = certificacoesRepository.listAll(con);

        System.out.println("\n--- Lista de Certificações ---");
        if (lista.isEmpty()) {
            System.out.println("Nenhuma certificação cadastrada.");
        } else {
            for (certificacoesModel c : lista) {
                System.out.println(c.getIdCertificacao() + " | Tipo: " + c.getTipo()
                        + " | Entidade: " + c.getEntidadeEmissora());
            }
        }
        System.out.println("------------------------------\n");
    }

    public void deleteCertificacao(Connection con, Scanner input) throws SQLException {
        listCertificacoes(con);
        System.out.print("Informe o ID da certificação que deseja remover: ");
        int id = input.nextInt();

        if (certificacoesRepository.delete(id, con)) {
            System.out.println("Certificação removida com sucesso!");
        } else {
            System.out.println("Nenhuma certificação encontrada com esse ID.");
        }
    }
}