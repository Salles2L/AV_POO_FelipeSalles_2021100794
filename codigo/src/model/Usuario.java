package model;

public abstract class Usuario {
    // Atributos privados (Conceito de Encapsulamento)
    private String nome;
    private int id;
    private String tipo;

    // Construtor padrão (sem parâmetros)
    public Usuario() {
    }

    // Construtor parametrizado
    public Usuario(String nome, int id, String tipo) {
        this.nome = nome; // 'this' diferencia o atributo do objeto do parâmetro
        this.id = id;
        this.tipo = tipo;
    }

    // Métodos Getters e Setters (Acesso seguro aos dados privados)
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }

    // Método polimórfico (será sobrescrito pelas subclasses)
    public String exibirInformacoes() {
        return "ID: " + id + " | Nome: " + nome + " | Perfil: " + tipo;
    }
}