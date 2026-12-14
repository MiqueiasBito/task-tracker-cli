# Task Tracker CLI

Aplicação de linha de comando em Java para gerenciar tarefas, construída como projeto de estudo a partir do [Task Tracker do roadmap.sh](https://roadmap.sh/projects/task-tracker). Não usa bibliotecas externas: a escrita e a leitura do JSON são feitas manualmente, com a API de arquivos do próprio Java.

## Funcionalidades

- Adicionar, atualizar e deletar tarefas
- Marcar tarefa como em andamento ou concluída
- Listar todas as tarefas ou filtrar por status (`todo`, `in-progress`, `done`)
- Persistir as tarefas em arquivo JSON entre execuções

## Pré-requisitos

- Java 11 ou superior (com `javac`). Testado com OpenJDK 25.

## Como compilar e executar

```bash
git clone https://github.com/MiqueiasBito/task-tracker-cli.git
cd task-tracker-cli
javac -d out $(find src -name '*.java')
java -cp out tarefas.Main add "Estudar Java"
```

## Comandos

```bash
java -cp out tarefas.Main add "Estudar Java"        # adiciona uma tarefa
java -cp out tarefas.Main update 1 "Estudar Java e revisar"  # edita a descrição
java -cp out tarefas.Main mark-in-progress 1        # marca como em andamento
java -cp out tarefas.Main mark-done 1               # marca como concluída
java -cp out tarefas.Main delete 1                  # remove a tarefa
java -cp out tarefas.Main list                      # lista todas
java -cp out tarefas.Main list done                 # lista só concluídas (todo, in-progress ou done)
```

Saída de exemplo:

```text
Tarefa adicionada (ID: 1).
[1] Estudar Java (todo)
```

## Dados salvos

As tarefas são salvas num arquivo `tarefas.json` no diretório atual, criado na primeira alteração e carregado no início de cada execução. Cada tarefa tem `id`, `descricao`, `status`, `criadaEm` e `atualizadaEm`:

```json
[
  {
    "id": 1,
    "descricao": "Estudar Java",
    "status": "todo",
    "criadaEm": "2026-12-14T18:30:52.780780935",
    "atualizadaEm": "2026-12-14T18:30:52.780780935"
  }
]
```

O arquivo é gerado pelo programa e está fora do versionamento (`.gitignore`).

## Estrutura

- `src/tarefas/Main.java` — comandos do terminal e validação de argumentos
- `src/tarefas/GerenciadorTarefas.java` — lista de tarefas, regras e `salvar()`/`carregar()` do JSON
- `src/tarefas/Tarefa.java` — modelo da tarefa, com status e datas de criação/atualização

## Observações

- IDs inválidos, comandos sem argumento e descrições vazias são tratados com mensagens simples, sem stack trace.
- Limitação conhecida: descrições com aspas ou barras invertidas ainda não são escapadas no JSON e podem gerar arquivo inválido.
