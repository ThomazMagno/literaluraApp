package br.com.alura.literaluraapp.repository;

import br.com.alura.literaluraapp.models.Autor;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface IAutorRepository extends JpaRepository<Autor,Long> {


    List<Autor> findAll();


    List<Autor> findByAnoNascimentoLessThanOrAnoFalecimentoGreaterThanEqual(int anoBuscado, int anoBuscado1);

    Optional<Autor> findFirstByNomeContainsIgnoreCase(String escritor);
}
