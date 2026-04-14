// Livro.java
public abstract class Livro {
    protected String nome;
    protected String descricao;
    private Double valor;
    protected String isbn;
    protected Autor autor;


    public Livro(Autor autor){
        this();
        this.autor = autor;
    }

    public Livro() {
        this.isbn = "000-000-00000-00-0";
    }

    //Construtor  padrão
    public Livro(String nome, String descricao, Double valor, String isbn, Autor autor) {
        this.nome = nome;
        this.descricao = descricao;
        this.valor = valor;
        this.isbn = isbn;
        this.autor = autor;
    }

    public void mostrarDetalhes() {

        String mensagem = "Imprimindo detalhes do livro";
        System.out.println(mensagem);
        System.out.println(nome);
        System.out.println(descricao);
        System.out.println(valor);
        System.out.println(isbn);
        if(this.temAutor()){
            autor.mostrarDetalhes();
        }
        System.out.println("------------------------");
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public Double getValor() {
        return valor;
    }

    public void setValor(Double valor) {
        this.valor = valor;
    }

    public Autor getAutor() {
        return autor;
    }

    public void setAutor(Autor autor) {
        this.autor = autor;
    }

    public String toString(){
        return "livro:"+ this.nome + this.descricao + this.valor + this.isbn + this.autor;
    }

    public abstract boolean aplicaDescontoDe(double porcentagem);

    private boolean temAutor() {
        return this.autor != null;
    }
}