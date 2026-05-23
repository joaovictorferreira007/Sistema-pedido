package com.projeto;

import com.projeto.dao.ClienteDAO;
import com.projeto.dao.PedidoDAO;
import com.projeto.model.Cliente;
import com.projeto.model.Pedido;
import com.projeto.service.ViaCepService;
import util.Menu;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        ClienteDAO clienteDAO = new ClienteDAO();
        PedidoDAO pedidoDAO = new PedidoDAO();

        int opcao;

        do {

            Menu.exibir();

            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {

                case 1:

                    System.out.print("Nome: ");
                    String nome = scanner.nextLine();

                    if (nome.trim().isEmpty()) {
                        System.out.println("Nome não pode ficar vazio!");
                        break;
                    }

                    System.out.print("Email: ");
                    String email = scanner.nextLine();

                    if (!email.contains("@") || email.trim().isEmpty()) {
                        System.out.println("Email inválido!");
                        break;
                    }

                    System.out.print("CEP: ");
                    String cep = scanner.nextLine();

                    if (cep.length() != 8 || !cep.matches("\\d+")) {
                        System.out.println("CEP inválido! Digite apenas 8 números.");
                        break;
                    }

                    String cidade = ViaCepService.buscarCidade(cep);

                    if (cidade.equals("Cidade não encontrada")) {
                        System.out.println("CEP não encontrado!");
                        break;
                    }

                    System.out.println("Cidade encontrada: " + cidade);

                    Cliente cliente = new Cliente(nome, email, cep, cidade);

                    clienteDAO.cadastrar(cliente);

                    break;

                case 2:

                    clienteDAO.listar();

                    break;

                case 3:

                    Cliente clienteAtualizado = new Cliente();

                    System.out.print("ID: ");
                    clienteAtualizado.setId(scanner.nextInt());
                    scanner.nextLine();

                    System.out.print("Novo nome: ");
                    clienteAtualizado.setNome(scanner.nextLine());

                    System.out.print("Novo email: ");
                    clienteAtualizado.setEmail(scanner.nextLine());

                    System.out.print("Novo CEP: ");
                    clienteAtualizado.setCep(scanner.nextLine());

                    clienteAtualizado.setCidade(
                            ViaCepService.buscarCidade(clienteAtualizado.getCep())
                    );

                    clienteDAO.atualizar(clienteAtualizado);

                    break;

                case 4:

                    System.out.print("ID do cliente: ");
                    int idExcluirCliente = scanner.nextInt();

                    clienteDAO.excluir(idExcluirCliente);

                    break;

                case 5:

                    System.out.print("Descrição do pedido: ");
                    String descricao = scanner.nextLine();

                    System.out.print("Valor: ");
                    double valor = scanner.nextDouble();

                    if (valor < 0) {
                        System.out.println("Valor inválido!");
                        break;
                    }

                    System.out.print("ID do cliente: ");
                    int clienteId = scanner.nextInt();

                    Pedido pedido = new Pedido(descricao, valor, clienteId);

                    pedidoDAO.cadastrar(pedido);

                    break;

                case 6:

                    pedidoDAO.listar();

                    break;

                case 7:

                    Pedido pedidoAtualizado = new Pedido();

                    System.out.print("ID do pedido: ");
                    pedidoAtualizado.setId(scanner.nextInt());
                    scanner.nextLine();

                    System.out.print("Nova descrição: ");
                    pedidoAtualizado.setDescricao(scanner.nextLine());

                    System.out.print("Novo valor: ");
                    pedidoAtualizado.setValor(scanner.nextDouble());

                    System.out.print("Novo cliente ID: ");
                    pedidoAtualizado.setClienteId(scanner.nextInt());

                    pedidoDAO.atualizar(pedidoAtualizado);

                    break;

                case 8:

                    System.out.print("ID do pedido: ");
                    int idPedido = scanner.nextInt();

                    pedidoDAO.excluir(idPedido);

                    break;

                case 0:

                    System.out.println("Encerrando...");

                    break;

                default:

                    System.out.println("Opção inválida!");
            }

        } while (opcao != 0);

        scanner.close();
    }
}