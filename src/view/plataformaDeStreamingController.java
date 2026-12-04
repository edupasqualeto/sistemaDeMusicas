package view;

import model.plataformaDeStreamingModel;
import repository.plataformaDeStreamingRepository;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Scanner;

public class plataformaDeStreamingController {

    public void createPlataforma(Connection con, Scanner input) throws SQLException {
        input.nextLine();

        System.out.println("Insira os dados para criar uma nova Plataforma de Streaming:");
        System.out.print("Nome da plataforma: ");
        String nome = input.nextLine();

        System.out.print("Site oficial (URL): ");
        String siteOficial = input.nextLine();

        plataformaDeStreamingModel pM = new plataformaDeStreamingModel(nome, siteOficial);
        plataformaDeStreamingRepository.create(pM, con);
        System.out.println("Plataforma cadastrada com sucesso!");
    }

    public void listPlataformas(Connection con) throws SQLException {
        ArrayList<plataformaDeStreamingModel> lista = plataformaDeStreamingRepository.listAll(con);

        System.out.println("\n--- Plataformas de Streaming ---");
        if (lista.isEmpty()) {
            System.out.println("Nenhuma plataforma cadastrada.");
        } else {
            for (plataformaDeStreamingModel p : lista) {
                System.out.println(p.getIdStreaming() + " | " + p.getNome() + " | " + p.getSiteOficial());
            }
        }
        System.out.println("--------------------------------\n");
    }

    public void deletePlataforma(Connection con, Scanner input) throws SQLException {
        listPlataformas(con);
        System.out.print("Informe o ID da plataforma que deseja remover: ");
        int id = input.nextInt();

        if (plataformaDeStreamingRepository.delete(id, con)) {
            System.out.println("Plataforma removida com sucesso!");
        } else {
            System.out.println("Nenhuma plataforma encontrada com esse ID.");
        }
    }
}