import java.util.*;
import java.util.stream.Collectors;

public class Streams {
    public static void main(String[] args) {


        List<String> pessoas = Arrays.asList(
                "Ana,Feminino",
                "Carlos,Masculino",
                "Julia,Feminino",
                "Rafael,Masculino"
        );


        List<String> mulheres = pessoas.stream()
                .filter(pessoa -> {


                    String[] dados = pessoa.split(",");
                    String sexo = dados[1];


                    if (sexo.equalsIgnoreCase("Feminino")) {
                        return true;
                    } else {
                        return false;
                    }

                })
                .collect(Collectors.toList());


        System.out.println("Mulheres do grupo:");
        mulheres.forEach(System.out::println);
    }
}
