package model;

public class Chamado {
    private int idChamado;
    private String descricao;
    private String status; // Aberto, Em Atendimento, Encerrado
    private String prioridade; // Baixa, Média, Alta
    private Solicitante solicitante; // Associação: o chamado TEM UM solicitante
    private Tecnico tecnicoAtribuido;  // Associação: o chamado PODE TER UM técnico

    // Construtor para abrir um novo chamado (inicia como 'Aberto' e sem técnico)
    public Chamado(int idChamado, String descricao, String prioridade, Solicitante solicitante) {
        this.idChamado = idChamado;
        this.descricao = descricao;
        this.prioridade = prioridade;
        this.solicitante = solicitante;
        this.status = "Aberto"; 
        this.tecnicoAtribuido = null; 
    }

    // Getters e Setters
    public int getIdChamado() { return idChamado; }
    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String getPrioridade() { return prioridade; }
    public void setPrioridade(String prioridade) { this.prioridade = prioridade; }
    public Solicitante getSolicitante() { return solicitante; }
    public Tecnico getTecnicoAtribuido() { return tecnicoAtribuido; }
    public void setTecnicoAtribuido(Tecnico tecnicoAtribuido) { this.tecnicoAtribuido = tecnicoAtribuido; }

    @Override
    public String toString() {
        String nomeTecnico = (tecnicoAtribuido != null) ? tecnicoAtribuido.getNome() : "Não atribuído";
        return "Chamado #" + idChamado + " [" + status + "] - " + descricao + 
               "\n  Prioridade: " + prioridade + " | Solicitante: " + solicitante.getNome() + 
               " | Técnico: " + nomeTecnico;
    }
}