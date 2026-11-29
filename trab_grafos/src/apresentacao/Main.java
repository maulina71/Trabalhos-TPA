package apresentacao;

import java.util.Scanner;
import negocio.ServicoGrade;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ServicoGrade servico = new ServicoGrade();
        int opcao = -1;

        while (opcao != 0) {
            System.out.println("\n=== SISTEMA DE GRADE CURRICULAR ===");
            System.out.println("1. Carregar grade do arquivo (grade.txt)");
            System.out.println("2. Adicionar nova Disciplina");
            System.out.println("3. Adicionar Pré-requisito");
            System.out.println("4. Mostrar o grafo (BFS)");
            System.out.println("5. Validar Grade (Detectar Ciclos)");
            System.out.println("6. Sugerir Ordem de Cursagem");
            System.out.println("7. Calcular Caminho Crítico");
            System.out.println("0. Sair");
            System.out.print("Escolha uma opção: ");
            
            try {
                opcao = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Por favor, digite um número válido.");
                continue;
            }

            switch (opcao) {
                case 1:
                    servico.carregarDeArquivo("src/grade.txt");
                    break;
                case 2:
                    System.out.print("Nome da disciplina: ");
                    String novaDisc = scanner.nextLine();
                    servico.adicionarDisciplina(novaDisc);
                    break;
                case 3:
                    System.out.print("Disciplina de Origem (Pré-requisito): ");
                    String origem = scanner.nextLine();
                    System.out.print("Disciplina de Destino (Que exige o pré-requisito): ");
                    String destino = scanner.nextLine();
                    servico.adicionarPreRequisito(origem, destino);
                    break;
                case 4:
                    System.out.print("Digite a disciplina de início para o BFS: ");
                    String inicioBfs = scanner.nextLine();
                    servico.mostrarGrafoBfs(inicioBfs);
                    break;
                case 5:
                    servico.validarGrade();
                    break;
                case 6:
                    servico.sugerirOrdem();
                    break;
                case 7:
                    servico.calcularCaminhoCritico();
                    break;
                case 0:
                    System.out.println("Saindo do sistema...");
                    break;
                default:
                    System.out.println("Opção inválida.");
            }
        }
        scanner.close();
    }
}
