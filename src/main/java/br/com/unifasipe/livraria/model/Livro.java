package br.com.unifasipe.livraria.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity                     // diz que esta classe representa uma tabela
@Table(name = "livros")     // nome da tabela no MySQL
public class Livro {

    @Id                                                   // chave primária
    @GeneratedValue(strategy = GenerationType.IDENTITY)   // AUTO_INCREMENT
    private Long id;

    private String titulo;

    private String autor;

    @Column(name = "codigo_isbn")       // nome da coluna no banco
    private String codigoIsbn;

    private BigDecimal preco;           // DECIMAL(10,2)

    @Column(name = "ano_publicacao")
    private LocalDate anoPublicacao;    // DATE

    public Livro() {
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public String getAutor() { return autor; }
    public void setAutor(String autor) { this.autor = autor; }

    public String getCodigoIsbn() { return codigoIsbn; }
    public void setCodigoIsbn(String codigoIsbn) { this.codigoIsbn = codigoIsbn; }

    public BigDecimal getPreco() { return preco; }
    public void setPreco(BigDecimal preco) { this.preco = preco; }

    public LocalDate getAnoPublicacao() { return anoPublicacao; }
    public void setAnoPublicacao(LocalDate anoPublicacao) { this.anoPublicacao = anoPublicacao; }
}