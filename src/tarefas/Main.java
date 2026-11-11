package tarefas;

public class Main {
    public static void main(String[] args) {
        Tarefa t = new Tarefa(1, "Estudar interfaces");
        // criei o objeto t, com id 1, e descrição "Estudar interfaces"

        System.out.println(t.getResumo());
        // aqui vai imprimir "1 Estudar interfaces todo"

        t.marcarEmAndamento();
        // marca o status da tarefa como in-progress

        System.out.println(t.getResumo());
        // mostra o resumo "1 Estudar interfaces in-progress"

        t.marcarEmAndamento();
        // vai mostrar que a tarefa 1 já está in-progress

        t.marcarConcluida();
        // vai marcar o status da tarefa como "done"

        t.marcarConcluida();
        // vai mostrar a mensagem que a tarefa 1 está "done".

        System.out.println(t.getResumo());
        // vai mostrar "1 Estudar interfaces (done)"

        t.setDescricao("   ");
        // vai negar e informar para definir uma descrição, não pode ficar vazia

        t.setDescricao("Estudar interfaces e listas");
        // vai definir uma nova descrição "Estudar interfaces e listas"

        System.out.println(t.getResumo());
        // mostra "1 Estudar interfaces e listas (done)"

        System.out.println("Criada em: " + t.getCriadaEm());
        // vai mostrar o momento em que foi criada no momento em que criou o objeto t

        System.out.println("Atualizada em: " + t.getAtualizadaEm());
        // vai mostrar o momento em que foi atualizada a descrição para "Estudar interfaces e listas"

    }
}
