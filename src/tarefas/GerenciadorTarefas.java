package tarefas;

import java.util.ArrayList;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;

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

    public void salvar() {
        StringBuilder texto = new StringBuilder();
        texto.append("[\n");
        boolean primeiro = true;
        for (Tarefa tarefa : tarefas) {
            if (!primeiro) {
                texto.append(",\n");
            }
            texto.append("  {\n");
            texto.append("    \"id\": ").append(tarefa.getId()).append(",\n");
            texto.append("    \"descricao\": \"").append(tarefa.getDescricao()).append("\",\n");
            texto.append("    \"status\": \"").append(tarefa.getStatus()).append("\",\n");
            texto.append("    \"criadaEm\": \"").append(tarefa.getCriadaEm()).append("\",\n");
            texto.append("    \"atualizadaEm\": \"").append(tarefa.getAtualizadaEm()).append("\"\n");
            texto.append("  }");
            primeiro = false;
        }
        texto.append("\n]\n");
        try {
            Files.writeString(Path.of("tarefas.json"), texto.toString());
        } catch (IOException erro){
            System.out.println("Erro ao salvar as tarefas: " + erro.getMessage());
        }
    }

    public void carregar() {
        Path caminho = Path.of("tarefas.json");
        if (!Files.exists(caminho)){
            // pergunta se estes arquivo existe e desolve true/false.

            return;
            // se não existir encerra o método na hora.
        }
        try {
            String conteudo = Files.readString(caminho);
            // lê o arquivo inteiro de uma vez e guarda na var conteúdo.

            String[] linhas = conteudo.split("\n");
            int id = 0;
            String descricao = null;
            String status = null;
            LocalDateTime criadaEm = null;
            LocalDateTime atualizadaEm = null;
            for (String linha : linhas) {
                String linhaLimpa = linha.trim();
                if (linhaLimpa.startsWith("\"id\"")){
                    int posicaoDoisPontos = linhaLimpa.indexOf(':');
                    // indexOf procura o caractere : na linha e devolve a posição dele.

                    String depoisDoisPontos = linhaLimpa.substring(posicaoDoisPontos + 1).trim();
                    // corta a String a partir da posição seguinte aos dois pontos.

                    if (depoisDoisPontos.endsWith(",")) {
                        depoisDoisPontos = depoisDoisPontos.substring(0, depoisDoisPontos.length() -1);
                        // pergunta se termina com ",". Se sim, corta tudo até antes do último caractere.

                    }
                    id = Integer.parseInt(depoisDoisPontos);
                }

                if (linhaLimpa.startsWith("\"descricao\"")) {
                    int posicaoDoisPontos = linhaLimpa.indexOf(':');
                    String depoisDoisPontos = linhaLimpa.substring(posicaoDoisPontos + 1).trim();
                    if (depoisDoisPontos.endsWith(",")) {
                        depoisDoisPontos = depoisDoisPontos.substring(0, depoisDoisPontos.length() -1);
                    }
                    descricao = depoisDoisPontos.substring(1, depoisDoisPontos.length()-1);
                }

                if (linhaLimpa.startsWith("\"status\"")){
                    int posicaoDoisPontos = linhaLimpa.indexOf(':');
                    String depoisDoisPontos = linhaLimpa.substring(posicaoDoisPontos + 1).trim();
                    if (depoisDoisPontos.endsWith(",")) {
                        depoisDoisPontos = depoisDoisPontos.substring(0, depoisDoisPontos.length() -1);
                    }
                    status = depoisDoisPontos.substring(1, depoisDoisPontos.length()-1);
                }

                if (linhaLimpa.startsWith("\"criadaEm\"")){
                    int posicaoDoisPontos = linhaLimpa.indexOf(':');
                    String depoisDoisPontos = linhaLimpa.substring(posicaoDoisPontos + 1).trim();
                    if (depoisDoisPontos.endsWith(",")){
                        depoisDoisPontos = depoisDoisPontos.substring(0, depoisDoisPontos.length() -1);
                    }
                    criadaEm = LocalDateTime.parse(depoisDoisPontos.substring(1, depoisDoisPontos.length() -1));
                }

                if (linhaLimpa.startsWith("\"atualizadaEm\"")){
                    int posicaoDoisPontos = linhaLimpa.indexOf(':');
                    String depoisDoisPontos = linhaLimpa.substring(posicaoDoisPontos + 1).trim();
                    atualizadaEm = LocalDateTime.parse(depoisDoisPontos.substring(1, depoisDoisPontos.length()-1));

                    Tarefa tarefaCarregada = new Tarefa(id, descricao, status, criadaEm, atualizadaEm);
                    tarefas.add(tarefaCarregada);
                    if (id >= proximoId) {
                        proximoId = id + 1;
                    }
                }
            }
        } catch (IOException erro) {
            System.out.println("Erro ao carregar as tarefas: " + erro.getMessage());
        }
    }
}
