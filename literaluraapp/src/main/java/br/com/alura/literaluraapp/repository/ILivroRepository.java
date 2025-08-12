package br.com.alura.literaluraapp.repository;

import br.com.alura.literaluraapp.models.Livro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface ILivroRepository extends JpaRepository<Livro, Long> {

    boolean existsByTitulo(String titulo);

    Livro findByTituloContainsIgnoreCase(String titulo);

    List<Livro> findByIdioma(String idioma);



    @Query("SELECT l FROM Livro l ORDER BY l.quantidadeDownload DESC LIMIT 10")
    List<Livro> findTop10ByTituloByQuantidadeDownload();
}
