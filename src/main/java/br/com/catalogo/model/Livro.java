package br.com.catalogo.model;

public class Livro {
    private String titulo;
    private String autor;
    private String ano;
    private String isbn;
    private String descricao;

    public Livro(String titulo, String autor, String ano, String isbn, String descricao) {
        this.titulo = titulo;
        this.autor = autor;
        this.ano = ano;
        this.isbn = isbn;
        this.descricao = descricao;
    }

    public String getTitulo() { return titulo; }
    public String getAutor() { return autor; }
    public String getAno() { return ano; }
    public String getIsbn() { return isbn; }
    public String getDescricao() { return descricao; }

    @Override
    public String toString() {
        return String.format("\nTítulo: %s\nAutor: %s\nAno: %s\nISBN: %s\nDescrição: %s\n", 
                titulo, autor, ano, isbn, descricao);
    }
}
