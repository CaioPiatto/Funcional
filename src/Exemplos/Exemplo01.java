package Exemplos;

import java.util.stream.IntStream;

public class Exemplo01 {

    public static void main(String[] args) {

        int[] v = {3, 5, 6, 2, 1, 10};
        IntStream fluxo = IntStream.of(v);

        //Selecionar os números pares e fazer a impressão

        //fluxo.filter(valor -> valor % 2 ==0) .sorted() .forEach(System.out::println);

        //fluxo.filter(valor -> valor % 2 ==0) .sorted() .forEach(System.out::println);

        //Selecionar apenas os números maiores que 3
        //fluxo.filter(valor -> valor > 3).map(valor -> valor+2).sorted().forEach(System.out::println);

        // Somar os elementos usando a função reduce
        int soma = fluxo.reduce(0, (total, i) -> total + i);
        System.out.println(soma);



    }

}
