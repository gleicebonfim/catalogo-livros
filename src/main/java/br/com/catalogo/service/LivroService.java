package br.com.catalogo.service;

import br.com.catalogo.model.Livro;
import br.com.catalogo.repository.LivroRepository;
import com.google.gson.*;

import org.apache.hc.client5.http.fluent.Request;
import java.util.List;

public class LivroService {
    LivroRepository repo = new LivroRepository();

    public void buscarDaAPI(String palavra) {
        try {
            String url = "https://www.googleapis.com/books/v1/volumes?q=" + palavra.replace(" ", "+");
            String json = Request.get(url).execute().returnContent().asString();

            JsonArray items = JsonParser.parseString(json)
                .getAsJsonObject().getAsJsonArray("items");

            for (JsonElement item : items) {
                JsonObject info = item.getAsJsonObject().getAsJsonObject("volumeInfo");

                String titulo = info.get("title").getAsString();
                String autor = info.has("authors") ? info.getAsJsonArray("authors").get(0).getAsString() : "Desconhecido";
                String ano = info.has("publishedDate") ? info.get("publishedDate").getAsString() : "-";
                String descricao = info.has("description") ? info.get("description").getAsString() : "-";
                String isbn = "-";
                if (info.has("industryIdentifiers")) {
                    isbn = info.getAsJsonArray("industryIdentifiers")
                               .get(0).getAsJsonObject().get("identifier").getAsString();
                }

                Livro livro = new Livro(titulo, autor, ano, isbn, descricao);
                repo.salvar(livro);
            }

            System.out.println("Livros salvos com sucesso!");

        } catch (Exception e) {
            System.out.println("Erro ao buscar: " + e.getMessage());
        }
    }

    public void listarTodos() {
        List<Livro> livros = repo.listar();
        livros.forEach(System.out::println);
    }

    public void buscarPorAutor(String autor) {
        repo.buscarPorAutor(autor).forEach(System.out::println);
    }

    public void buscarPorTitulo(String titulo) {
        repo.buscarPorTitulo(titulo).forEach(System.out::println);
    }
}
