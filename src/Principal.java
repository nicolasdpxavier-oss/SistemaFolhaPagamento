import java.util.ArrayList;
import java.util.Scanner;

public class Principal {

    private static final Scanner entrada = new Scanner(System.in);
    private static final ArrayList<Colaborador> colaboradores = new ArrayList<>();

    public static void main(String[] args) {
        int opcao;

        do {
            System.out.println("\n===== SISTEMA DE FOLHA DE PAGAMENTO =====");
            System.out.println("1 - Cadastrar colaborador padrão");
            System.out.println("2 - Cadastrar colaborador comissionado");
            System.out.println("3 - Cadastrar colaborador de produção");
            System.out.println("4 - Listar colaboradores");
            System.out.println("5 - Calcular folha de pagamento");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");

            opcao = lerInt();

            switch (opcao) {
                case 1 -> cadastrarPadrao();
                case 2 -> cadastrarComissionado();
                case 3 -> cadastrarProducao();
                case 4 -> listarColaboradores();
                case 5 -> calcularFolhaPagamento();
                case 0 -> System.out.println("Encerrando o sistema...");
                default -> System.out.println("Opção inválida!");
            }
        } while (opcao != 0);

        entrada.close();
    }

    private static void cadastrarPadrao() {
        System.out.println("\n--- Cadastro de colaborador padrão ---");
        int matricula = lerMatricula();
        String nome = lerNome();
        colaboradores.add(new ColaboradorPadrao(matricula, nome));
        System.out.println("Colaborador cadastrado com sucesso!");
    }

    private static void cadastrarComissionado() {
        System.out.println("\n--- Cadastro de colaborador comissionado ---");
        int matricula = lerMatricula();
        String nome = lerNome();
        System.out.print("Valor total das vendas: R$ ");
        double vendas = lerDoubleNaoNegativo();
        System.out.print("Percentual de comissão: ");
        double percentual = lerDoubleNaoNegativo();
        colaboradores.add(new ColaboradorComissionado(matricula, nome, vendas, percentual));
        System.out.println("Colaborador cadastrado com sucesso!");
    }

    private static void cadastrarProducao() {
        System.out.println("\n--- Cadastro de colaborador de produção ---");
        int matricula = lerMatricula();
        String nome = lerNome();
        System.out.print("Quantidade de peças produzidas: ");
        int quantidade = lerIntNaoNegativo();
        System.out.print("Valor por peça: R$ ");
        double valor = lerDoubleNaoNegativo();
        colaboradores.add(new ColaboradorProducao(matricula, nome, quantidade, valor));
        System.out.println("Colaborador cadastrado com sucesso!");
    }

    private static void listarColaboradores() {
        System.out.println("\n--- COLABORADORES CADASTRADOS ---");
        if (colaboradores.isEmpty()) {
            System.out.println("Nenhum colaborador cadastrado.");
            return;
        }
        for (Colaborador colaborador : colaboradores) {
            colaborador.exibirDados();
        }
    }

    private static void calcularFolhaPagamento() {
        System.out.println("\n--- FOLHA DE PAGAMENTO ---");
        if (colaboradores.isEmpty()) {
            System.out.println("Não existem colaboradores cadastrados.");
            return;
        }
        double totalFolha = 0;
        for (Colaborador colaborador : colaboradores) {
            totalFolha += colaborador.calcularSalarioFinal();
        }
        System.out.println("Quantidade de colaboradores: " + colaboradores.size());
        System.out.printf("Valor total da folha: R$ %.2f%n", totalFolha);
    }

    private static int lerMatricula() {
        while (true) {
            System.out.print("Matrícula: ");
            int matricula = lerInt();
            if (matricula <= 0) {
                System.out.println("A matrícula deve ser positiva.");
                continue;
            }
            if (matriculaExiste(matricula)) {
                System.out.println("Essa matrícula já está cadastrada.");
                continue;
            }
            return matricula;
        }
    }

    private static boolean matriculaExiste(int matricula) {
        for (Colaborador colaborador : colaboradores) {
            if (colaborador.getMatricula() == matricula) {
                return true;
            }
        }
        return false;
    }

    private static String lerNome() {
        String nome;
        do {
            System.out.print("Nome completo: ");
            nome = entrada.nextLine().trim();
            if (nome.isEmpty()) {
                System.out.println("O nome não pode ficar vazio.");
            }
        } while (nome.isEmpty());
        return nome;
    }

    private static int lerInt() {
        while (true) {
            try {
                return Integer.parseInt(entrada.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.print("Digite um número inteiro válido: ");
            }
        }
    }

    private static int lerIntNaoNegativo() {
        while (true) {
            int valor = lerInt();
            if (valor >= 0) {
                return valor;
            }
            System.out.print("O valor não pode ser negativo. Tente novamente: ");
        }
    }

    private static double lerDoubleNaoNegativo() {
        while (true) {
            try {
                String texto = entrada.nextLine().trim().replace(',', '.');
                double valor = Double.parseDouble(texto);
                if (Double.isFinite(valor) && valor >= 0) {
                    return valor;
                }
                System.out.print("Digite um valor válido e não negativo: ");
            } catch (NumberFormatException e) {
                System.out.print("Digite um número válido: ");
            }
        }
    }
}
