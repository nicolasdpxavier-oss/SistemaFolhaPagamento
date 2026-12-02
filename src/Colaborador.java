import java.text.NumberFormat;
import java.util.Locale;

public abstract class Colaborador {

    public static final double SALARIO_BASE = 2000.00;

    private final int matricula;
    private final String nome;
    private final double salarioBase;

    public Colaborador(int matricula, String nome) {
        this.matricula = matricula;
        this.nome = nome;
        this.salarioBase = SALARIO_BASE;
    }

    public int getMatricula() {
        return matricula;
    }

    public String getNome() {
        return nome;
    }

    public double getSalarioBase() {
        return salarioBase;
    }

    public abstract double calcularSalarioFinal();

    public void exibirDados() {
        System.out.println("------------------------------");
        System.out.println("Matrícula: " + matricula);
        System.out.println("Nome: " + nome);
        System.out.println("Salário base: " + formatarMoeda(salarioBase));
        System.out.println("Salário final: " + formatarMoeda(calcularSalarioFinal()));
    }

    protected String formatarMoeda(double valor) {
        return NumberFormat.getCurrencyInstance(Locale.forLanguageTag("pt-BR")).format(valor);
    }
}