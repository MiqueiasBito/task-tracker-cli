package tarefas;

import java.util.ArrayList;

public class GerenciadorTarefas {
    private ArrayList<Tarefa> tarefas;
    private int proximoId;

    public GerenciadorTarefas() {
        tarefas = new ArrayList<>();
        proximoId = 1;
    }

    private Tarefa buscarPorId(int id) {
        //O método nasce. Ele recebe um número (o id procurado) e promete devolver uma Tarefa — ou null, que conta como "nenhuma Tarefa". Essa promessa é a "assinatura": quem chamar vai receber um desses dois.

        for (Tarefa t : tarefas) {
            if (t.getId() == id) {
                return t;
            }
        }
        // Três informações nesta linha, separadas pelos : (dois pontos):
        //- Tarefa t — "a cada volta do loop, vou chamar a tarefa da vez de t". É a declaração da variável temporária: você está dizendo o tipo (Tarefa) e o apelido (t) dela.
        //- tarefas — de onde ela vai pegar: a lista de atributo, uma tarefa por vez, do início ao fim.
        //- : — "para cada... pegue da..."
        //Você não criou a tarefa aqui, e t não é um objeto novo: é um apontador para uma tarefa que já existe dentro da lista. Cada volta do loop ele aponta para a próxima. Quando o loop acaba, t deixa de existir (nasceu e morre dentro do for).

        return null;
    }

    public void adicionar(String descricao) {
        if (descricao.isBlank()) {
            System.out.println("A descrição não pode ficar vazia.");
        } else {
            Tarefa nova = new Tarefa(proximoId, descricao);
            tarefas.add(nova);
            System.out.println("Tarefa adicionada " + "(ID: " + nova.getId() + ").");
            proximoId++;
        }
    }

    public void atualizar(int id, String descricao) {
        Tarefa tarefaEncontrada = buscarPorId(id);
        if (tarefaEncontrada == null) {
            System.out.println("Tarefa " + id + " não encontrada.");
        } else if (descricao.isBlank()) {
            System.out.println("A descrição não pode ficar vazia.");
        } else {
            tarefaEncontrada.setDescricao(descricao);
            System.out.println("Tarefa " + id + " atualizada.");
        }
    }

    public void remover(int id) {
        Tarefa tarefaEncontrada = buscarPorId(id);

        if (tarefaEncontrada == null) {
            System.out.println("Tarefa " + id + " não encontrada.");
        } else {
            tarefas.remove(tarefaEncontrada);
            System.out.println("Tarefa " + id + " removida."); 
        }
    }

    public void marcarEmAndamento(int id) {
        Tarefa tarefaEncontrada = buscarPorId(id);

        if (tarefaEncontrada == null) {
            System.out.println("Tarefa " + id + " não encontrada.");
        } else {
            tarefaEncontrada.marcarEmAndamento();
        }
    }

    public void marcarConcluida(int id) {
        Tarefa tarefaEncontrada = buscarPorId(id);

        if (tarefaEncontrada == null) {
            System.out.println("Tarefa " + id + " não encontrada.");
        } else {
            tarefaEncontrada.marcarConcluida();
        }
    }

    public void listar() {

        if (tarefas.isEmpty()) {
            System.out.println("Não há tarefas para listar.");
        } else {
            for (Tarefa tarefa : tarefas) {
                System.out.println(tarefa.getResumo());
            }
        }
    }

    public void listar(String status) {
        if (tarefas.isEmpty()) {
            System.out.println("Não há tarefas para listar.");
        } else {
            boolean encontrou = false;
            for (Tarefa tarefa : tarefas) {
                if (tarefa.getStatus().equals(status)) {
                    encontrou = true;
                    System.out.println(tarefa.getResumo());
                }
            }
            if (!encontrou) {
                System.out.println("Não há tarefas com este status.");
            }
        }
    }
}
