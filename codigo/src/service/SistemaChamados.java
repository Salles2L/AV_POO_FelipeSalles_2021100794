package service;

import model.*;
import util.GerenciadorLog;
import java.util.ArrayList;

public class SistemaChamados {
    // Agrupamento de objetos usando ArrayList
    private ArrayList<Usuario> usuarios = new ArrayList<>();
    private ArrayList<Chamado> chamados = new ArrayList<>();
    private int proximoIdChamado = 1;

    public void cadastrarUsuario(Usuario usuario) {
        usuarios.add(usuario);
        GerenciadorLog.registrar("Usuário cadastrado: " + usuario.getNome() + " (ID: " + usuario.getId() + ")");
    }

    public void abrirChamado(String descricao, String prioridade, int idSolicitante) {
        Solicitante sol = localizarSolicitante(idSolicitante);
        if (sol == null) {
            throw new IllegalArgumentException("Solicitante não encontrado com o ID fornecido.");
        }
        Chamado novo = new Chamado(proximoIdChamado++, descricao, prioridade, sol);
        chamados.add(novo);
        GerenciadorLog.registrar("Chamado #" + novo.getIdChamado() + " aberto por " + sol.getNome());
    }

    public void atribuirEAtenderChamado(int idChamado, int idTecnico) {
        Chamado chamado = localizarChamado(idChamado);
        Tecnico tecnico = localizarTecnico(idTecnico);

        if (chamado == null) throw new IllegalArgumentException("Chamado não encontrado.");
        if (tecnico == null) throw new IllegalArgumentException("Técnico não encontrado.");

        chamado.setTecnicoAtribuido(tecnico);
        chamado.setStatus("Em Atendimento");
        GerenciadorLog.registrar("Chamado #" + idChamado + " atribuído ao técnico " + tecnico.getNome());
    }

    public void fecharChamado(int idChamado) {
        Chamado chamado = localizarChamado(idChamado);
        if (chamado == null) throw new IllegalArgumentException("Chamado não encontrado.");
        
        chamado.setStatus("Encerrado");
        GerenciadorLog.registrar("Chamado #" + idChamado + " foi encerrado.");
    }

    public void listarUsuarios() {
        System.out.println("\n--- LISTA DE USUÁRIOS DO SISTEMA ---");
        for (Usuario u : usuarios) {
            // Polimorfismo em ação: cada objeto responde conforme sua classe real
            System.out.println(u.exibirInformacoes());
        }
    }

    public void listarChamados() {
        System.out.println("\n--- LISTA DE CHAMADOS ---");
        if (chamados.isEmpty()) {
            System.out.println("Nenhum chamado registrado.");
        }
        for (Chamado c : chamados) {
            System.out.println(c);
            System.out.println("-----------------------------------");
        }
    }

    // Métodos auxiliares de busca
    private Solicitante localizarSolicitante(int id) {
        for (Usuario u : usuarios) {
            if (u.getId() == id && u instanceof Solicitante) {
                return (Solicitante) u;
            }
        }
        return null;
    }

    private Tecnico localizarTecnico(int id) {
        for (Usuario u : usuarios) {
            if (u.getId() == id && u instanceof Tecnico) {
                return (Tecnico) u;
            }
        }
        return null;
    }

    private Chamado localizarChamado(int id) {
        for (Chamado c : chamados) {
            if (c.getIdChamado() == id) return c;
        }
        return null;
    }
}