public class CadastroDeLivros{

    public static void main(String[] args){

        Autor autor = new Autor();
        autor.setNome("Rodrigo Turini");
        autor.setEmail("rodrigo.turini@caelun.com.br");
        autor.setCpf("123.456.789.10");

        Livro livro = new LivroFisico(autor);
        livro.setNome("Java 8 Prático");
        livro.setDescricao("Novos recursos de linguagem");
        livro.setValor(59.90);
        livro.setIsbn("987-85-66250-46-6");

        livro.mostrarDetalhes();

        Autor outroAutor = new Autor();
        outroAutor.setNome("Paulo Silveira");
        outroAutor.setEmail("paulo.silveira@caelu.com.br");
        outroAutor.setCpf("423.124.789.10");

        Livro outroLivro = new LivroFisico(outroAutor);
        outroLivro.setNome("Lógica de Programação");
        outroLivro.setDescricao("Crie seus primeiros prgramas");
        outroLivro.setValor(59.90);
        outroLivro.setIsbn("987-85-66250-22-0");

        outroLivro.mostrarDetalhes();
    }
}