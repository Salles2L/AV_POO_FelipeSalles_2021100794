package main;

import model.Solicitante;
import model.Tecnico;
import service.SistemaChamados;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        SistemaChamados sistema = new SistemaChamados();

        // Carga inicial de dados (Mock) para facilitar os testes no seu vídeo
        try {
            sistema.cadastrarUsuario(new Solicitante("Carlos Silva", 101, "TI"));
            sistema.cadastrarUsuario(new Solicitante("Ana Souza", 102, "RH"));
            sistema.cadastrarUsuario(new Tecnico("Roberto Oliveira", 201, "Redes"));
            sistema.cadastrarUsuario(new Tecnico("Julia Costa", 202, "Hardware"));
        } catch (Exception e) {
            System.out.println("Erro na carga inicial: " + e.getMessage());
        }

        int opcao = -1;

        // Identificação Obrigatória exigida no enunciado
        System.out.println("=================================================");
        System.out.println("DISCIPLINA: POO EM JAVA - PROJETO DE SISTEMA DE CHAMADOS");
        System.out.println("Aluno: Felipe Salles de Lima");
        System.out.println("ID ENTREGA: TUTORIAL-2026-FELIPE-SALLES");
        System.out.println("=================================================");

        // Loop do Menu Interativo
        do {
            System.out.println("\n--- MENU PRINCIPAL ---");
            System.out.println("1 - Listar Usuários");
            System.out.println("2 - Abrir Novo Chamado");
            System.out.println("3 - Atribuir Técnico e Atender Chamado");
            System.out.println("4 - Encerrar/Fechar Chamado");
            System.out.println("5 - Listar Todos os Chamados");
            System.out.println("0 - Sair do Sistema");
            System.out.print("Escolha uma opção: ");

            // PARTE 8 - Tratamento de Exceções com try-catch
            try {
                String entrada = scanner.nextLine();
                opcao = Integer.parseInt(entrada); // Pode lançar NumberFormatException se não for número

                switch (opcao) {
                    case 1:
                        sistema.listarUsuarios();
                        break;
                    case 2:
                        System.out.print("Digite a descrição do problema: ");
                        String desc = scanner.nextLine();
                        System.out.print("Digite a prioridade (Baixa/Média/Alta): ");
                        String prioridade = scanner.nextLine();
                        System.out.print("Digite o ID do Solicitante: ");
                        int idSol = Integer.parseInt(scanner.nextLine());
                        
                        sistema.abrirChamado(desc, prioridade, idSol);
                        System.out.println("✔ Chamado aberto com sucesso!");
                        break;
                    case 3:
                        System.out.print("Digite o ID do Chamado: ");
                        int idChamadoAtrib = Integer.parseInt(scanner.nextLine());
                        System.out.print("Digite o ID do Técnico: ");
                        int idTec = Integer.parseInt(scanner.nextLine());
                        
                        sistema.atribuirEAtenderChamado(idChamadoAtrib, idTec);
                        System.out.println("✔ Técnico atribuído e chamado em atendimento!");
                        break;
                    case 4:
                        System.out.print("Digite o ID do Chamado a encerrar: ");
                        int idChamadoFechar = Integer.parseInt(scanner.nextLine());
                        
                        sistema.fecharChamado(idChamadoFechar);
                        System.out.println("✔ Chamado encerrado com sucesso!");
                        break;
                    case 5:
                        sistema.listarChamados();
                        break;
                    case 0:
                        System.out.println("A encerrar o sistema... Até logo!");
                        break;
                    default:
                        System.out.println("⚠ Opção inválida! Escolha um número de 0 a 5.");
                }
            } catch (NumberFormatException e) {
                System.out.println("⚠ Erro de Entrada: Por favor, digite apenas números inteiros.");
            } catch (IllegalArgumentException e) {
                // Captura os erros de negócio lançados pelo SistemaChamados (ex: ID não encontrado)
                System.out.println("⚠ Erro de Validação: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("⚠ Ocorreu um erro inesperado: " + e.getMessage());
            }

        } while (opcao != 0);

        scanner.close();
    }
}