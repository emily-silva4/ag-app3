package model;

public class Produto {

    private int id;
    private String nome;
    private double preco;
    private int estoque;

    // Construtor padrão
    public Produto() {
        this.id = 0;
        this.nome = "nome";
        this.preco = 0;
        this.estoque = 0;
    }

    // Construtor parametrizado
    public Produto(int id, String nome, double preco, int estoque) {
        this.id = id;
        this.nome = nome;
        setPreco(preco);
        setEstoque(estoque);
    }

    // Métodos específicos
    public void adicionarEstoque(int quantidade) {
        if (quantidade > 0) {
            estoque += quantidade;
        }
    }

    public void removerEstoque(int quantidade) {
        if (quantidade > 0 && quantidade <= estoque) {
            estoque -= quantidade;
        } else {
            System.out.println("Estoque insuficiente!");
        }
    }

    // Getters e Setters (com validação)
    public int getId() {
        return id;
    }

    public void setId(int id) {
        if (id > 0) {
            this.id = id;
        }
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        if (!nome.isEmpty()) {
            this.nome = nome;
        }
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        if (preco >= 0) {
            this.preco = preco;
        }
    }

    public int getEstoque() {
        return estoque;
    }

    public void setEstoque(int estoque) {
        if (estoque >= 0) {
            this.estoque = estoque;
        }
    }

    // toString sobrescrito
    @Override
    public String toString() {
        return "ID: " + id +
               " | Nome: " + nome +
               " | Preço: R$" + preco +
               " | Estoque: " + estoque;
    }
}