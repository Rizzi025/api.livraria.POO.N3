package br.com.unifasipe.livraria.repository;

import br.com.unifasipe.livraria.model.Livro;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LivroRepository extends JpaRepository<Livro, Long> {
}