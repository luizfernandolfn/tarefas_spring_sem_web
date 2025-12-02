package br.com.alura.screenmatch;

import br.com.alura.screenmatch.model.DadosTarefa;
import br.com.alura.screenmatch.service.ConsumoAPI;
import br.com.alura.screenmatch.service.ConverteDados;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ScreenmatchApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(ScreenmatchApplication.class, args);
	}

    @Override
    public void run(String... args) throws Exception {
        var consumoAPI = new ConsumoAPI();
        var json = consumoAPI.obterDados("https://jsonplaceholder.typicode.com/todos/1");
        //System.out.println(json);

        ConverteDados converteDados = new ConverteDados();
        DadosTarefa dadosTarefa = converteDados.obterDados(json, DadosTarefa.class);

        System.out.println(dadosTarefa);

    }
}
