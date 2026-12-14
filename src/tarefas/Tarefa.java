package tarefas;

import java.time.LocalDateTime;

public class Tarefa {
    private int id;
    private String descricao;
    private String status;
    private LocalDateTime criadaEm;
    private LocalDateTime atualizadaEm;


    public Tarefa(int id, String descricao) {
        this.id = id;
        this.descricao = descricao;
        status = "todo";
        criadaEm = LocalDateTime.now();
        atualizadaEm = criadaEm;
    }


    public Tarefa (int id, String descricao, String status, LocalDateTime criadaEm, LocalDateTime atualizadaEm) {
        this.id = id;
        this.descricao = descricao;
        this.status = status;
        this.criadaEm = criadaEm;
        this.atualizadaEm = atualizadaEm;
    }

    public int getId() {
        return id;
    }

    public String getDescricao() {
        return descricao;
    }

    public String getStatus() {
        return status;
    }

    public LocalDateTime getCriadaEm() {
        return criadaEm;
    }

    public LocalDateTime getAtualizadaEm() {
        return atualizadaEm;
    }

    public String getResumo() {
        return "[" + getId() + "]" + " " + getDescricao() + " " + "(" + getStatus() + ")";
    }

    public void setDescricao(String descricao) {
        if (descricao.isBlank()) {
            System.out.println("A descrição não pode ficar vazia.");
        } else {
            this.descricao = descricao;
            atualizadaEm = LocalDateTime.now();
        }
    }

    public void marcarEmAndamento() {
        if (status.equals("in-progress")) {
            System.out.println("A tarefa " + getId() + " já está em andamento.");
        } else {
            this.setStatus("in-progress");
            System.out.println("Tarefa " + getId() + " marcada como em andamento.");
        }
    }

    public void marcarConcluida() {
        if (status.equals("done")) {
            System.out.println("A tarefa " + getId() + " já está concluída.");
        } else {
            this.setStatus("done");
            System.out.println("Tarefa " + getId() + " marcada como concluída.");
        }
    }

    private void setStatus(String status) {
        this.status = status;
        atualizadaEm = LocalDateTime.now();
    }
}
