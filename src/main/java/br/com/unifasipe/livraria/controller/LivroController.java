package br.com.unifasipe.livraria.controller;

import br.com.unifasipe.livraria.model.Livro;
import br.com.unifasipe.livraria.repository.LivroRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController                 // classe que responde requisições HTTP com JSON
@RequestMapping("/livros")      // todas as rotas começam com /livros
public class LivroController {

    private final LivroRepository repository;

    // o Spring entrega o repository pronto aqui (injeção de dependência)
    public LivroController(LivroRepository repository) {
        this.repository = repository;
    }

    // POST /livros -> salva um novo livro
    @PostMapping
    public ResponseEntity<Livro> salvar(@RequestBody Livro livro) {
        Livro salvo = repository.save(livro);
        return ResponseEntity.status(HttpStatus.CREATED).body(salvo); // 201
    }

    // GET /livros -> lista todos
    @GetMapping
    public List<Livro> listar() {
        return repository.findAll();
    }

    // GET /livros/{id} -> busca por id
    @GetMapping("/{id}")
    public ResponseEntity<Livro> buscarPorId(@PathVariable Long id) {
        return repository.findById(id)
                .map(ResponseEntity::ok)                       // achou: 200
                .orElse(ResponseEntity.notFound().build());    // não achou: 404
    }

    // PUT /livros/{id} -> atualiza um livro existente
    @PutMapping("/{id}")
    public ResponseEntity<Livro> atualizar(@PathVariable Long id, @RequestBody Livro dados) {
        return repository.findById(id)
                .map(livro -> {
                    livro.setTitulo(dados.getTitulo());
                    livro.setAutor(dados.getAutor());
                    livro.setCodigoIsbn(dados.getCodigoIsbn());
                    livro.setPreco(dados.getPreco());
                    livro.setAnoPublicacao(dados.getAnoPublicacao());
                    return ResponseEntity.ok(repository.save(livro));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // DELETE /livros/{id} -> exclui um livro
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {
        if (!repository.existsById(id)) {
            return ResponseEntity.notFound().build();   // 404
        }
        repository.deleteById(id);
        return ResponseEntity.noContent().build();      // 204
    }
}