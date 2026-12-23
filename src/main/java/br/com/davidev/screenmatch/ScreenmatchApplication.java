package br.com.davidev.screenmatch;

import br.com.davidev.screenmatch.model.DadosEpisodio;
import br.com.davidev.screenmatch.model.DadosSerie;
import br.com.davidev.screenmatch.model.DadosTemporada;
import br.com.davidev.screenmatch.service.ConsumoAPI;
import br.com.davidev.screenmatch.service.ConverteDados;
import org.jspecify.annotations.NonNull;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.ArrayList;
import java.util.List;

@SpringBootApplication
public class ScreenmatchApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(ScreenmatchApplication.class, args);
	}

    @Override
    public void run(String @NonNull ... args) throws Exception {
        ConsumoAPI consumoApi = new ConsumoAPI();
        System.out.println("--------------------------------------------------------------");
        var json = consumoApi.obterDados("https://www.omdbapi.com/?t=sintonia&Season=1&apikey=f0069b7b");
//        System.out.println(json);
//        json = consumoApi.obterDados("https://coffee.alexflipnote.dev/random.json");
        System.out.println(json);
        ConverteDados conversor = new ConverteDados();
        DadosSerie dados = conversor.obterDados(json, DadosSerie.class);
        System.out.println("\nOs dados da série são -> " + dados);

        json = consumoApi.obterDados("https://www.omdbapi.com/?t=sintonia&season=1&episode=2&apikey=f0069b7b");
        DadosEpisodio dadosEpisodio = conversor.obterDados(json, DadosEpisodio.class);
        System.out.println("\nos dados do episódio -> " + dadosEpisodio);

        List<DadosTemporada> temporadas = new ArrayList<>();
        for (int i = 1; i<= dados.totalTemporadas(); i++){
            json = consumoApi.obterDados("https://www.omdbapi.com/?t=sintonia&season=" + i + "&apikey=f0069b7b");
//            System.out.println("JSON DA TEMPORADA " + i);
//            System.out.println(json);
            DadosTemporada dadosTemporada = conversor.obterDados(json, DadosTemporada.class);
            temporadas.add(dadosTemporada);
        }
        temporadas.forEach(temporada -> {
            System.out.println("Temporada: " + temporada.numeroEpisodio());
            System.out.println("Episódios: " + temporada.episodios());
            System.out.println("--------------------------------");
        });
    }
}
