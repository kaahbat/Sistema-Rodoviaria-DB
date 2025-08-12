package rodoviariaBD.ui;

import rodoviariaBD.service.OperacoesBanco;
import java.util.InputMismatchException;
import java.util.Scanner;


public class MenuUI {
    private final Scanner scanner;
    private final OperacoesBanco operacoes;

    public MenuUI() {
        this.scanner = new Scanner(System.in);
        this.operacoes = new OperacoesBanco();
    }

    public void iniciar() {
        int opcao;
        do {
            exibirMenuPrincipal();
            opcao = lerOpcao();

            switch (opcao) {
                case 1: lidarComConsultaPassageiro(); break;
                case 2: lidarComListagemOnibus(); break;
                case 3: lidarComBuscaLinhas(); break;
                case 4: lidarComListagemMotoristas(); break;
                case 5: lidarComUpdateTelefoneMotorista(); break;
                case 6: lidarComDeletePassagem(); break;
                case 0: System.out.println("\nSaindo do sistema. Até logo!"); break;
                default: System.out.println("\nOpção inválida. Por favor, tente novamente.");
            }
            if (opcao != 0) {
                System.out.print("\nPressione Enter para continuar...");
                scanner.nextLine();
            }
        } while (opcao != 0);
        scanner.close();
    }

    private void exibirMenuPrincipal() {
        System.out.println("\n===== SISTEMA DE GERENCIAMENTO DA RODOVIÁRIA =====");
        System.out.println("--- Consultas ---");
        System.out.println("1. Consultar Passageiro por CPF");
        System.out.println("2. Listar Ônibus por Empresa");
        System.out.println("3. Buscar Linhas por Origem");
        System.out.println("4. Listar Motoristas por Empresa");
        System.out.println("--- Atualizações ---");
        System.out.println("5. Atualizar Telefone de Motorista");
        System.out.println("6. Deletar Passagem");
        System.out.println("-------------------------------------------------");
        System.out.println("0. Sair");
        System.out.println("==================================================");
    }

    private int lerOpcao() {
        try {
            System.out.print(">> Escolha uma opção: ");
            int opcao = scanner.nextInt();
            scanner.nextLine(); // Limpa o buffer do scanner
            return opcao;
        } catch (InputMismatchException e) {
            System.out.println("[ERRO] Por favor, digite apenas números.");
            scanner.nextLine();
            return -1;
        }
    }

    private void lidarComConsultaPassageiro() {
        System.out.print(">> Digite o CPF do passageiro (apenas números): ");
        String cpf = scanner.nextLine();
        operacoes.consultarPassageiroPorCPF(cpf);
    }

    private void lidarComListagemOnibus() {
        System.out.print(">> Digite o ID da Empresa de Transporte: ");
        int idEmpresa = scanner.nextInt();
        scanner.nextLine();
        operacoes.listarOnibusPorEmpresa(idEmpresa);
    }
    
    private void lidarComBuscaLinhas() {
        System.out.print(">> Digite a cidade de origem: ");
        String origem = scanner.nextLine();
        operacoes.buscarLinhasPorOrigem(origem);
    }
    
    private void lidarComListagemMotoristas() {
        System.out.print(">> Digite o ID da Empresa de Transporte: ");
        int idEmpresa = scanner.nextInt();
        scanner.nextLine();
        operacoes.listarMotoristasPorEmpresa(idEmpresa);
    }

    private void lidarComUpdateTelefoneMotorista() {
        System.out.print(">> Digite o CPF do motorista a ser atualizado: ");
        String cpf = scanner.nextLine();
        System.out.print(">> Digite o NOVO telefone: ");
        String novoTelefone = scanner.nextLine();
        operacoes.atualizarTelefoneMotorista(cpf, novoTelefone);
    }

    private void lidarComDeletePassagem() {
        System.out.print(">> Digite o ID da passagem a ser deletada: ");
        int idPassagem = scanner.nextInt();
        scanner.nextLine();
        operacoes.deletarPassagem(idPassagem);
    }
}