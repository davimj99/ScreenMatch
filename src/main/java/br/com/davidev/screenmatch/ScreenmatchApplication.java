package br.com.davidev.screenmatch;

import br.com.davidev.screenmatch.model.DadosEpisodio;
import br.com.davidev.screenmatch.model.DadosSerie;
import br.com.davidev.screenmatch.service.ConsumoAPI;
import br.com.davidev.screenmatch.service.ConverteDados;
import org.jspecify.annotations.NonNull;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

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

    }
}
