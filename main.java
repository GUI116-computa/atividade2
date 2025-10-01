import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        // Exemplos de uso para teste:
        Pessoa u1 = new Usuario("Ana", "ana@email.com", "202301");
        Material m1 = new Livro("Java Básico", "2020", "Carlos Silva");
        Emprestimo e1 = new Emprestimo(LocalDate.now(), LocalDate.now().plusDays(7), u1, m1);
        e1.exibirDetalhes();

        System.out.println("-----");

        Pessoa f1 = new Funcionario("Carlos", "carlos@empresa.com", "Bibliotecário");
        Material m2 = new Revista("Tecnologia Hoje", "2023", "Edição 45");
        Emprestimo e2 = new Emprestimo(LocalDate.of(2025, 10, 1),
                                       LocalDate.of(2025, 10, 15),
                                       f1, m2);
        e2.exibirDetalhes();
    }
}
