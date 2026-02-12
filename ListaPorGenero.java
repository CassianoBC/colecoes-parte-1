import java.util.*;
import java.util.stream.Collectors;

public class ListaPorGenero {
    public static void main(String[] args) {
        List<Pessoa> pessoas = Arrays.asList(
            new Pessoa("Cassiano", "Masculino"),
            new Pessoa("João", "Masculino"),
            new Pessoa("Ana", "Feminino"),
            new Pessoa("Denise", "Feminino"),
            new Pessoa("Maria", "Feminino"),
            new Pessoa("Pedro", "Masculino"),
            new Pessoa("Carlos", "Masculino")
        );

        Map<String, List<Pessoa>> pessoasPorGenero = pessoas.stream()
            .collect(Collectors.groupingBy(Pessoa::getGenero));

        System.out.println(pessoasPorGenero);
    }
}
