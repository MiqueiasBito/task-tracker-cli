package tarefas;

public class Main {
    public static void main(String[] args) {


        GerenciadorTarefas g = new GerenciadorTarefas();


        g.adicionar("Comprar pão");
        g.adicionar("Ir ao supermercado");
        g.listar();
        g.marcarEmAndamento(1);
        g.marcarConcluida(2);
        g.listar("done");

        GerenciadorTarefas g1 = new GerenciadorTarefas();

        g1.listar();
        g1.marcarEmAndamento(0);
        g1.marcarConcluida(1);
    }
}
