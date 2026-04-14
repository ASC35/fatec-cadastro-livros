public class AplicaDescontoDe {
    public static void main(String[] args) {

        Autor autor = new Autor();
        Livro livro = new LivroFisico(autor);
        livro.setValor(59.90);

        System.out.println("Valor atual: " + livro.getValor());

        if (!livro.aplicaDescontoDe(0.1)) {
            System.out.println("Desconto não pode ser maior que 30%");
        } else {
            System.out.println(("Valor com desconto: " + livro.getValor()));
        }

        if (!livro.aplicaDescontoDe(0.4)) {
            System.out.println("Desconto de 40% não pode ser maior que 30%");
        } else {
            System.out.println(("Valor com desconto: " + livro.getValor()));
        }
    }
}