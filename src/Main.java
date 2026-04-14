public class Main {
    public static void main(String[] args) {

        Autor autor = new Autor();
        Livro livro = new LivroFisico(autor);

        livro.setNome("Java 8 prático");
        livro.setDescricao("Novos Recursos da Linguagem");
        livro.setValor(59.90);
        livro.setIsbn("987-85-66250-46-6");
        System.out.println("O nome do livro é: " + livro.getNome());
    }
}