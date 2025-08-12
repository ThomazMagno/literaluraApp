package br.com.alura.literaluraapp.livraria;

import br.com.alura.literaluraapp.config.ConsumoApiGutendex;
import br.com.alura.literaluraapp.config.ConverterDados;
import br.com.alura.literaluraapp.models.Autor;
import br.com.alura.literaluraapp.models.Livro;
import br.com.alura.literaluraapp.models.LivrosRespostasApi;
import br.com.alura.literaluraapp.records.DadosLivro;
import br.com.alura.literaluraapp.repository.IAutorRepository;
import br.com.alura.literaluraapp.repository.ILivroRepository;
import jakarta.transaction.Transactional;
import org.springframework.dao.InvalidDataAccessApiUsageException;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.*;

public class MenuLivraria {

    private Scanner sc = new Scanner(System.in);
    private ConsumoApiGutendex consumoApi = new ConsumoApiGutendex();
    private ConverterDados converter = new ConverterDados();
    private static String API_BASE = "https://gutendex.com/books/?search=";
    //var json = consumoApi.obtenerDatos("https://gutendex.com/books/?ids=1513");
    //var json = consumoApi.obtenerDatos("https://gutendex.com/books/?search=Romeo%20and%20Juliet");
    private List<Livro> dadosLivro = new ArrayList<>();
    private ILivroRepository livroRepository;
    private IAutorRepository autorRepository;
    public MenuLivraria(ILivroRepository livroRepository, IAutorRepository autorRepository) {
        this.livroRepository = livroRepository;
        this.autorRepository = autorRepository;
    }

    public void consumo(){
        var opcao = -1;
        while (opcao != 0){
            var menu = """
                    
                    |***************************************************|
                    |*****    BEM VINDO A LIVRARIA TMZ.ONLINE     ******|
                    |***************************************************|
                    
                    1 - Adicionar Livro por Nome
                    2 - Livros buscados
                    3 - Buscar livro por Nome
                    4 - Buscar todos os Autores de livros buscados
                    5 - Buscar Autores por ano
                    6 - Buscar Livros por Idioma
                    7 - Top 10 Livros mais Procurados
                    8 - Buscar Autor por Nome
                   
                    
               
                    0 - Sair
                    
                    """;

            try {
                System.out.println(menu);
                opcao = sc.nextInt();
                sc.nextLine();
            } catch (InputMismatchException e) {

                System.out.println("|****************************************|");
                System.out.println("|  Por favor, insira um número válido.  |");
                System.out.println("|****************************************|\n");
                sc.nextLine();
                continue;
            }



            switch (opcao){
                case 1:
                    buscarLivroNaWeb();
                    break;
                case 2:
                    livrosBuscados();
                    break;
                case 3:
                    buscarLivroPorNome();
                    break;
                case 4:
                    BuscarAutores();
                    break;
                case 5:
                    buscarAutoresPorAno();
                    break;
                case 6:
                    buscarLivrosPorIdioma();
                    break;
                case 7:
                    top10LivrosMaisProcurados();
                    break;
                case 8:
                    buscarAutorPorNome();
                    break;
                case 0:
                    opcao = 0;
                    System.out.println("|********************************|");
                    System.out.println("|    Aplicação encerrada. Bye!    |");
                    System.out.println("|********************************|\n");
                    break;
                default:
                    System.out.println("|*********************|");
                    System.out.println("|  Opcião Incorreta. |");
                    System.out.println("|*********************|\n");
                    System.out.println("Tente uma nova Opção");
                    consumo();
                    break;
            }
        }
    }

//    private Livro getDadosLivro(){
//        System.out.println("Coloque o nome do livro: ");
//        var nomeLivro = sc.nextLine().toLowerCase();
//        var json = consumoApi.obterDados(API_BASE + nomeLivro.replace(" ", "%20"));
//        //System.out.println("JSON INICIAL: " + json);
//        LivrosRespostasApi dados = converter.converterDadosJsonAJava(json, LivrosRespostasApi.class);
//
//        if (dados != null && dados.getResultadoLivros() != null && !dados.getResultadoLivros().isEmpty()) {
//            DadosLivro primeiroLivro = dados.getResultadoLivros().get(0); // Obtener el primer libro de la lista
//            return new Livro(primeiroLivro);
//        } else {
//            System.out.println("Não encontram resultados para a busca.");
//            return null;
//        }
//    }
private Livro getDadosLivro() {
    System.out.println("Coloque o nome do livro: ");
    var nomeLivro = sc.nextLine().toLowerCase();

    // Monta a URL com codificação UTF-8 (funciona com acentos e espaços)
    String url = API_BASE + URLEncoder.encode(nomeLivro, StandardCharsets.UTF_8);

    // Busca JSON da API Gutendex
    var json = consumoApi.obterDados(url);

    // DEBUG: mostrar retorno bruto da API
    System.out.println("\n=== JSON RETORNADO PELA API ===");
    System.out.println(json);
    System.out.println("=== FIM DO JSON ===\n");

    // Converte JSON para objeto Java
    LivrosRespostasApi dados = converter.converterDadosJsonAJava(json, LivrosRespostasApi.class);

    // Evita NullPointerException e lista vazia
    if (dados == null || dados.getResultadoLivros() == null || dados.getResultadoLivros().isEmpty()) {
        System.out.println("Não foram encontrados resultados para: " + nomeLivro);
        return null;
    }

    // Pega o primeiro livro retornado
    DadosLivro primeiroLivro = dados.getResultadoLivros().get(0);
    return new Livro(primeiroLivro);
}



    private void buscarLivroNaWeb() {
        Livro livro = getDadosLivro();

        if (livro == null){
            System.out.println("Livro não encontrado. o valor é nulo");
            return;
        }

        //dadosLivro.add(livro);
        try{
            boolean livroExists = livroRepository.existsByTitulo(livro.getTitulo());
            if (livroExists){
                System.out.println("O livro ja existe na base de dados!");
            }else {
                livroRepository.save(livro);
                System.out.println(livro.toString());
            }
        }catch (InvalidDataAccessApiUsageException e){
            System.out.println("Não se pode persisitir no livro buscado!");
        }
    }

    @Transactional
    private void livrosBuscados(){
        //datosLibro.forEach(System.out::println);
        List<Livro> livros = livroRepository.findAll();
        if (livros.isEmpty()) {
            System.out.println("Não encontra-se o livro na base de dados.");
        } else {
            System.out.println("Livros encontardos na base de dados:");
            for (Livro livro : livros) {
                System.out.println(livro.toString());
            }
        }
    }

    private void buscarLivroPorNome() {
        System.out.println("Ingrese Titulo libro que quiere buscar: ");
        var titulo = sc.nextLine();
        Livro livroBuscado = livroRepository.findByTituloContainsIgnoreCase(titulo);
        if (livroBuscado != null) {
            System.out.println("O livro buscado foi: " + livroBuscado);
        } else {
            System.out.println("O livro com o titulo '" + titulo + "' não foi encontrado.");
        }
    }

    private  void BuscarAutores(){
        //LISTAR AUTORES DE LIBROS BUSCADOS
        List<Autor> autores = autorRepository.findAll();

        if (autores.isEmpty()) {
            System.out.println("Não se encontram livros na base de dados. \n");
        } else {
            System.out.println("Livros encontrados na base de dados: \n");
            Set<String> autoresUnicos = new HashSet<>();
            for (Autor autor : autores) {
                // add() retorna true si el nombre no estaba presente y se añade correctamente
                if (autoresUnicos.add(autor.getNome())){
                    System.out.println(autor.getNome()+'\n');
                }
            }
        }
    }

    private void  buscarLivrosPorIdioma(){
        System.out.println("Coloque o idioma do livro que quer buscar: \n");
        System.out.println("|***********************************|");
        System.out.println("|  Opção - es : Livros em espanhol. |");
        System.out.println("|  Opção - en : Livros em inglês.  |");
        System.out.println("|***********************************|\n");

        var idioma = sc.nextLine();
        List<Livro> livrosPorIdioma = livroRepository.findByIdioma(idioma);

        if (livrosPorIdioma.isEmpty()) {
            System.out.println("Não foram enconrtrados livros na base de dados.");
        } else {
            System.out.println("Livros com idioma encontrados na base de dados:");
            for (Livro livro : livrosPorIdioma) {
                System.out.println(livro.toString());
            }
        }

    }

    private void buscarAutoresPorAno() {
//        //BUSCAR AUTORES POR ANIO

        System.out.println("Indica o ano para consultar que autores estão vivos: \n");
        var anoBuscado = sc.nextInt();
        sc.nextLine();

        List<Autor> autoresVivos = autorRepository.findByAnoNascimentoLessThanOrAnoFalecimentoGreaterThanEqual(anoBuscado, anoBuscado);

        if (autoresVivos.isEmpty()) {
            System.out.println("Não foram encontrados autores vivos no ano " + anoBuscado + ".");
        } else {
            System.out.println("Os autores que estavam vivos no ano " + anoBuscado + " são:");
            Set<String> autoresUnicos = new HashSet<>();

            for (Autor autor : autoresVivos) {
                if (autor.getAnoNascimento() != null && autor.getAnoFalecimento() != null) {
                    if (autor.getAnoNascimento() <= anoBuscado && autor.getAnoFalecimento() >= anoBuscado) {
                        if (autoresUnicos.add(autor.getNome())) {
                            System.out.println("Autor: " + autor.getNome());
                        }
                    }
                }
            }
        }
    }

    private void top10LivrosMaisProcurados(){
        List<Livro> top10Livros = livroRepository.findTop10ByTituloByQuantidadeDownload();
        if (!top10Livros.isEmpty()){
            int index = 1;
            for (Livro livro: top10Livros){
                System.out.printf("Livro %d: %s Autor: %s Procurados: %d\n",
                        index, livro.getTitulo(), livro.getAutores().getNome(), livro.getQuantidadeDownload());
                index++;
            }
            //top10Libros.forEach(l-> System.out.printf("Libro: %s Autor: %s Descargas: %s\n",
            //       l.getTitulo(), l.getAutores().getNombre(), l.getCantidadDescargas()));
        }
    }


    private void buscarAutorPorNome() {
        System.out.println("Insira o nome do escritor que quer procurar: ");
        var escritor = sc.nextLine();
        Optional<Autor> escritorBuscado = autorRepository.findFirstByNomeContainsIgnoreCase(escritor);
        if (escritorBuscado != null) {
            System.out.println("\nO escritor buscado foi: " + escritorBuscado.get().getNome());

        } else {
            System.out.println("\nO escritor com o titulo '" + escritor + "' não foi encontrado.");
        }
    }
}
