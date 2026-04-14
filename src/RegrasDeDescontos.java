public class RegrasDeDescontos {
    public static void main(String[] args) {
        Autor autor = new Autor();
        autor.setNome("Rodrigo Turini");

        Livro livro = new MiniLivro(autor);
        livro.setValor(39.90);

        if (!livro.aplicaDescontoDe(0.3)) {
            System.out.println("Desconto não pode ser aplicado (MiniLivro)");
        } else {
            System.out.println("Valor do Livro com desconto: " + livro.getValor());
        }

        Ebook ebook = new Ebook(autor);
        ebook.setValor(29.90);

        if (!ebook.aplicaDescontoDe(0.1)) {
            System.out.println("Desconto não pode ser aplicado (Ebook)");
        } else {
            System.out.println("Valor do Ebook com desconto: " + ebook.getValor());
        }

        LivroFisico livrofisico = new LivroFisico(autor);
        livrofisico.setValor(59.90);

        System.out.println("A taxa de impressão é: " + livrofisico.getTaxaImpressao());
    }
}
