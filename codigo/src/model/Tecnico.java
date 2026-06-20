package model;

// 'extends' indica que Tecnico herda de Usuario (Conceito de Herança)
public class Tecnico extends Usuario {
    private String especialidade;

    public Tecnico() {
        super(); // Chama o construtor padrão da superclasse
    }

    public Tecnico(String nome, int id, String Blacklist) {
        // 'super' passa os dados para o construtor da classe pai (Usuario)
        super(nome, id, "Técnico");
        this.especialidade = Blacklist;
    }

    public String getEspecialidade() { return especialidade; }
    public void setEspecialidade(String especialidade) { this.especialidade = especialidade; }

    // @Override indica que estamos aplicando Polimorfismo (redefinindo o método do pai)
    @Override
    public String exibirInformacoes() {
        return super.exibirInformacoes() + " | Especialidade: " + especialidade;
    }
}