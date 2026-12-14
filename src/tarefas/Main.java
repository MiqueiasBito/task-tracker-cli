package tarefas;

public class Main {
    public static void main(String[] args) {
        GerenciadorTarefas g = new GerenciadorTarefas();
        g.carregar();

        if (args.length == 0) {
            System.out.println("Digite um comando.");
            return;
        }

        switch (args[0]) {
            case "add":
            if (args.length < 2) {
                System.out.println("Faltou a descrição da tarefa.");
            } else {
                g.adicionar(args[1]);
                g.salvar();
            }
            break;

            case "list":
            if (args.length == 1) {
                g.listar();
            } else {
                g.listar(args[1]);
            }
            break;

            case "delete":
            if (args.length < 2) {
                System.out.println("Faltou o ID da tarefa.");
            } else {
                try {
                    int id = Integer.parseInt(args[1]);
                    g.remover(id);
                    g.salvar();
                } catch (NumberFormatException erro) {
                    System.out.println("ID inválido " + args[1] + ". Informe um número.");
                }
            }
            break;

            case "mark-in-progress":
            if (args.length < 2) {
                System.out.println("Uso: mark-in-progress <id>");
            } else {
                try {
                    int id = Integer.parseInt(args[1]);
                    g.marcarEmAndamento(id);
                    g.salvar();
                } catch (NumberFormatException erro) {
                    System.out.println("ID inválido: " + args[1] + ". Informe um número.");
                }
            }
            break;

            case "mark-done":
            if (args.length < 2) {
                System.out.println("Uso: mark-done <id>");
            } else {
                try {
                    int id = Integer.parseInt(args[1]);
                    g.marcarConcluida(id);
                    g.salvar();
                } catch (NumberFormatException erro) {
                    System.out.println("ID inválido: " + args[1] + ". Informe um número.");
                }
            }
            break;

            case "update":
            if (args.length < 3) {
                System.out.println("Uso: update <id> \"<nova descrição>\"");
            } else {
                try {
                    int id = Integer.parseInt(args[1]);
                    g.atualizar(id, args[2]);
                    g.salvar();
                } catch (NumberFormatException erro) {
                    System.out.println("ID inválido: " + args[1] + ". Informe um número.");
                }
            }
            break;

            default:
            System.out.println("Comando desconhecido: " + args[0]);
            break;
        }
    }
}
