package model;

public class Solicitante extends Usuario {
    private String departamento;

    public Solicitante() {
        super();
    }

    public Solicitante(String nome, int id, String departamento) {
        super(nome, id, "Solicitante");
        this.departamento = departamento;
    }

    public String getDepartamento() { return departamento; }
    public void setDepartamento(String departamento) { this.departamento = departamento; }

    @Override
    public String exibirInformacoes() {
        return super.exibirInformacoes() + " | Departamento: " + departamento;
    }
}