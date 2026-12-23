package br.com.davidev.screenmatch.principal;

import br.com.davidev.screenmatch.service.ConsumoAPI;

import java.util.Scanner;

public class Principal {
    Scanner leitura = new Scanner(System.in);
    private ConsumoAPI consumo = new ConsumoAPI();

    private final String ENDERECO = "https://www.omdbapi.com/?t=";
    private final String API_KEY = "&apikey=f0069b7b";

    public void exibeMenu(){
        System.out.println("--------------------------------------------------------------");
        System.out.println("Digite o nome da série para busca");
        String nomeSerie = leitura.nextLine();
        System.out.println("--------------------------------------------------------------");
        var json = consumo.obterDados(ENDERECO + nomeSerie.replace(" ", "+") + API_KEY);

        // "https://www.omdbapi.com/?t=sintonia=&apikey=f0069b7b"

    }
}
