package Exercicio02;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.function.Predicate;

public record Empregado(String nome, int anosExperiencia, double salario) {
    public static void main(String[] args) {
        List<Empregado> lista = new ArrayList<>();
        lista.add(new Empregado("C", 3, 10));
        lista.add(new Empregado("D", 10, 10));
        lista.add(new Empregado("B", 10, 100));
        lista.add(new Empregado("A", 25, 1000));

        //predicado ---> filtro logico para selecionar o campo de experiencia
        Predicate<Empregado> filtro = e -> e.anosExperiencia() >= 5;

        /*lista.stream()
                .map(e -> new Empregado(e.nome(), e.anosExperiencia(),
                        e.salario() * (e.anosExperiencia() >= 5 ? 1.20 : 1.10)))
                //usado para por e ordem alfabética
                .sorted(Comparator.comparing(Empregado::nome))
                .forEach(System.out::println); lista.stream()*/

        List<Empregado> aux = lista.stream()
                .map(e -> new Empregado(e.nome(), e.anosExperiencia(),
                        e.salario() * (filtro.test(e) ? 1.20 : 1.10)))
                //usado para por e ordem alfabética
                .sorted(Comparator.comparing(Empregado::nome))
                .toList();

        aux.forEach(System.out::println);


    }

}

