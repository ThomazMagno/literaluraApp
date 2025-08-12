package br.com.alura.literaluraapp;

import br.com.alura.literaluraapp.livraria.MenuLivraria;
import br.com.alura.literaluraapp.repository.IAutorRepository;
import br.com.alura.literaluraapp.repository.ILivroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class LiteraluraappApplication implements CommandLineRunner {

	@Autowired
	private ILivroRepository livroRepository;
	@Autowired
	private IAutorRepository autorRepository;

	public static void main(String[] args) {

		SpringApplication.run(LiteraluraappApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {

		MenuLivraria livraria = new MenuLivraria(livroRepository, autorRepository);
		livraria.consumo();
	}

}
