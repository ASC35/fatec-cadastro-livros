public class CarrinhoDeCompras {
    private double total;

    public void adiciona(Livro livro){
        System.out.println("Adicionando: " + livro);
        total += livro.getValor();
    }

    public double getTotal(){
        return total;
    }

    /*public void adiciona(Ebook livro){
        System.out.println("Adicionando: " + livro);
    }*/

}
