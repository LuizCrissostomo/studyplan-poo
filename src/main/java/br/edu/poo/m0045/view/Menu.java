package br.edu.poo.m0045.view;

import br.edu.poo.m0045.dao.DisciplinaDAO;
import br.edu.poo.m0045.dao.TarefaDAO;
import br.edu.poo.m0045.model.Disciplina;
import br.edu.poo.m0045.model.StatusTarefa;
import br.edu.poo.m0045.model.Tarefa;
import br.edu.poo.m0045.service.FeriadoService;

import java.io.IOException;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;
import java.util.function.UnaryOperator;

public class Menu {

    private static final DateTimeFormatter FORMATO_DATA =
            DateTimeFormatter.ofPattern("dd/MM/uuuu").withResolverStyle(ResolverStyle.STRICT);

    private final Scanner scanner = new Scanner(System.in);
    private final DisciplinaDAO disciplinaDao = new DisciplinaDAO();
    private final TarefaDAO tarefaDao = new TarefaDAO();
    private final FeriadoService feriadoService = new FeriadoService();

    public void iniciar() {
        int opcao;
        do {
            System.out.println();
            System.out.println("===== STUDYPLAN =====");
            System.out.println("1 - Disciplinas");
            System.out.println("2 - Tarefas");
            System.out.println("3 - Feriados nacionais (API)");
            System.out.println("0 - Sair");
            opcao = lerInteiro("Escolha uma opção: ");

            switch (opcao) {
                case 1 -> menuDisciplinas();
                case 2 -> menuTarefas();
                case 3 -> {
                    listarFeriados();
                    pausar();
                }
                case 0 -> System.out.println("Até mais!");
                default -> System.out.println("Opção inválida.");
            }
        } while (opcao != 0);
    }

    private void menuDisciplinas() {
        int opcao;
        do {
            System.out.println();
            System.out.println("--- DISCIPLINAS ---");
            System.out.println("1 - Cadastrar");
            System.out.println("2 - Listar");
            System.out.println("3 - Atualizar");
            System.out.println("4 - Excluir");
            System.out.println("0 - Voltar");
            opcao = lerInteiro("Escolha uma opção: ");

            try {
                switch (opcao) {
                    case 1 -> cadastrarDisciplina();
                    case 2 -> listarDisciplinas();
                    case 3 -> atualizarDisciplina();
                    case 4 -> excluirDisciplina();
                    case 0 -> { }
                    default -> System.out.println("Opção inválida.");
                }
            } catch (SQLException e) {
                System.out.println("Erro de banco de dados: " + e.getMessage());
            } catch (IllegalArgumentException e) {
                System.out.println("Dados inválidos: " + e.getMessage());
            }

            if (opcao != 0) {
                pausar();
            }
        } while (opcao != 0);
    }

    private void menuTarefas() {
        int opcao;
        do {
            System.out.println();
            System.out.println("--- TAREFAS ---");
            System.out.println("1 - Cadastrar");
            System.out.println("2 - Listar todas");
            System.out.println("3 - Listar por disciplina");
            System.out.println("4 - Atualizar");
            System.out.println("5 - Alterar status");
            System.out.println("6 - Excluir");
            System.out.println("0 - Voltar");
            opcao = lerInteiro("Escolha uma opção: ");

            try {
                switch (opcao) {
                    case 1 -> cadastrarTarefa();
                    case 2 -> listarTarefas();
                    case 3 -> listarTarefasPorDisciplina();
                    case 4 -> atualizarTarefa();
                    case 5 -> alterarStatus();
                    case 6 -> excluirTarefa();
                    case 0 -> { }
                    default -> System.out.println("Opção inválida.");
                }
            } catch (SQLException e) {
                System.out.println("Erro de banco de dados: " + e.getMessage());
            } catch (IllegalArgumentException e) {
                System.out.println("Dados inválidos: " + e.getMessage());
            }

            if (opcao != 0) {
                pausar();
            }
        } while (opcao != 0);
    }

    private void cadastrarDisciplina() throws SQLException {
        String nome = lerValidado("Nome: ", Disciplina::validarNome);
        String professor = lerValidado("Professor: ", Disciplina::validarProfessor);
        String semestre = lerValidado("Semestre (ex: 2026.2): ", Disciplina::validarSemestre);
        Disciplina d = new Disciplina(nome, professor, semestre);
        disciplinaDao.inserir(d);
        System.out.println("Disciplina cadastrada: " + d);
    }

    private boolean listarDisciplinas() throws SQLException {
        List<Disciplina> lista = disciplinaDao.listar();
        if (lista.isEmpty()) {
            System.out.println("Nenhuma disciplina cadastrada.");
            return false;
        }
        lista.forEach(System.out::println);
        return true;
    }

    private void atualizarDisciplina() throws SQLException {
        if (!listarDisciplinas()) {
            return;
        }
        int id = lerInteiro("Id da disciplina a atualizar: ");
        Optional<Disciplina> encontrada = disciplinaDao.buscarPorId(id);
        if (encontrada.isEmpty()) {
            System.out.println("Disciplina não encontrada.");
            return;
        }
        Disciplina d = encontrada.get();
        d.setNome(lerValidado("Novo nome (" + d.getNome() + "): ", d.getNome(), Disciplina::validarNome));
        d.setProfessor(lerValidado("Novo professor (" + d.getProfessor() + "): ", d.getProfessor(),
                Disciplina::validarProfessor));
        d.setSemestre(lerValidado("Novo semestre (" + d.getSemestre() + "): ", d.getSemestre(),
                Disciplina::validarSemestre));
        if (disciplinaDao.atualizar(d)) {
            System.out.println("Disciplina atualizada: " + d);
        }
    }

    private void excluirDisciplina() throws SQLException {
        if (!listarDisciplinas()) {
            return;
        }
        int id = lerInteiro("Id da disciplina a excluir: ");
        String confirmacao = lerTexto("As tarefas dessa disciplina também serão apagadas. Confirma (S/N)? ");
        if (!confirmacao.equalsIgnoreCase("S")) {
            System.out.println("Operação cancelada.");
            return;
        }
        if (disciplinaDao.excluir(id)) {
            System.out.println("Disciplina excluída.");
        } else {
            System.out.println("Disciplina não encontrada.");
        }
    }

    private void cadastrarTarefa() throws SQLException {
        Disciplina disciplina = escolherDisciplina();
        if (disciplina == null) {
            return;
        }
        String titulo = lerTexto("Título: ");
        String descricao = lerTexto("Descrição (opcional): ");
        LocalDate prazo = lerData("Prazo (dd/MM/aaaa): ");
        if (prazo.isBefore(LocalDate.now())) {
            System.out.println("O prazo não pode ser uma data que já passou.");
            return;
        }
        avisarFeriado(prazo);
        Tarefa t = new Tarefa(titulo, descricao, prazo, disciplina.getId());
        tarefaDao.inserir(t);
        System.out.println("Tarefa cadastrada: " + t);
    }

    private boolean listarTarefas() throws SQLException {
        List<Tarefa> lista = tarefaDao.listar();
        if (lista.isEmpty()) {
            System.out.println("Nenhuma tarefa cadastrada.");
            return false;
        }
        lista.forEach(System.out::println);
        return true;
    }

    private void listarTarefasPorDisciplina() throws SQLException {
        Disciplina disciplina = escolherDisciplina();
        if (disciplina == null) {
            return;
        }
        List<Tarefa> lista = tarefaDao.listarPorDisciplina(disciplina.getId());
        if (lista.isEmpty()) {
            System.out.println("Essa disciplina não tem tarefas.");
            return;
        }
        lista.forEach(System.out::println);
    }

    private void atualizarTarefa() throws SQLException {
        if (!listarTarefas()) {
            return;
        }
        int id = lerInteiro("Id da tarefa a atualizar: ");
        Optional<Tarefa> encontrada = tarefaDao.buscarPorId(id);
        if (encontrada.isEmpty()) {
            System.out.println("Tarefa não encontrada.");
            return;
        }
        Tarefa t = encontrada.get();
        String descricaoAtual = t.getDescricao() == null ? "" : t.getDescricao();
        t.setTitulo(lerTexto("Novo título (" + t.getTitulo() + "): ", t.getTitulo()));
        t.setDescricao(lerTexto("Nova descrição (" + descricaoAtual + "): ", descricaoAtual));
        t.setPrazo(lerData("Novo prazo (" + t.getPrazo().format(FORMATO_DATA) + "): ", t.getPrazo()));
        avisarFeriado(t.getPrazo());
        if (tarefaDao.atualizar(t)) {
            System.out.println("Tarefa atualizada: " + t);
        }
    }

    private void alterarStatus() throws SQLException {
        if (!listarTarefas()) {
            return;
        }
        int id = lerInteiro("Id da tarefa: ");
        Optional<Tarefa> encontrada = tarefaDao.buscarPorId(id);
        if (encontrada.isEmpty()) {
            System.out.println("Tarefa não encontrada.");
            return;
        }
        Tarefa t = encontrada.get();
        StatusTarefa[] opcoes = StatusTarefa.values();
        for (int i = 0; i < opcoes.length; i++) {
            System.out.println((i + 1) + " - " + opcoes[i].getRotulo());
        }
        int escolha = lerInteiro("Novo status: ");
        if (escolha < 1 || escolha > opcoes.length) {
            System.out.println("Opção inválida.");
            return;
        }
        t.setStatus(opcoes[escolha - 1]);
        tarefaDao.atualizar(t);
        System.out.println("Status atualizado: " + t);
    }

    private void excluirTarefa() throws SQLException {
        if (!listarTarefas()) {
            return;
        }
        int id = lerInteiro("Id da tarefa a excluir: ");
        String confirmacao = lerTexto("Confirma a exclusão (S/N)? ");
        if (!confirmacao.equalsIgnoreCase("S")) {
            System.out.println("Operação cancelada.");
            return;
        }
        if (tarefaDao.excluir(id)) {
            System.out.println("Tarefa excluída.");
        } else {
            System.out.println("Tarefa não encontrada.");
        }
    }

    private Disciplina escolherDisciplina() throws SQLException {
        if (!listarDisciplinas()) {
            System.out.println("Cadastre uma disciplina antes.");
            return null;
        }
        int id = lerInteiro("Id da disciplina: ");
        Optional<Disciplina> encontrada = disciplinaDao.buscarPorId(id);
        if (encontrada.isEmpty()) {
            System.out.println("Disciplina não encontrada.");
            return null;
        }
        return encontrada.get();
    }

    private void listarFeriados() {
        int ano = lerInteiro("Ano (ex: 2026): ");
        try {
            List<FeriadoService.Feriado> lista = feriadoService.listarPorAno(ano);
            if (lista.isEmpty()) {
                System.out.println("Nenhum feriado encontrado para " + ano + ".");
                return;
            }
            lista.forEach(f -> System.out.println(f.getData().format(FORMATO_DATA) + " - " + f.getNome()));
        } catch (IOException e) {
            System.out.println("Não foi possível consultar a API de feriados: " + e.getMessage());
        }
    }

    private void avisarFeriado(LocalDate data) {
        try {
            feriadoService.buscarFeriado(data).ifPresent(f ->
                    System.out.println("Atenção: " + data.format(FORMATO_DATA)
                            + " é feriado nacional (" + f.getNome() + ")."));
        } catch (IOException e) {
            System.out.println("Não foi possível consultar os feriados agora: " + e.getMessage());
        }
    }

    private void pausar() {
        System.out.print("Pressione Enter para continuar...");
        scanner.nextLine();
    }

    private String lerTexto(String mensagem) {
        System.out.print(mensagem);
        return scanner.nextLine().trim();
    }

    private String lerTexto(String mensagem, String padrao) {
        String texto = lerTexto(mensagem);
        return texto.isBlank() ? padrao : texto;
    }

    private String lerValidado(String mensagem, UnaryOperator<String> validador) {
        return lerValidado(mensagem, null, validador);
    }

    private String lerValidado(String mensagem, String padrao, UnaryOperator<String> validador) {
        while (true) {
            String texto = lerTexto(mensagem);
            if (texto.isBlank() && padrao != null) {
                return padrao;
            }
            try {
                return validador.apply(texto);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private int lerInteiro(String mensagem) {
        while (true) {
            String texto = lerTexto(mensagem);
            try {
                return Integer.parseInt(texto);
            } catch (NumberFormatException e) {
                System.out.println("Digite um número válido.");
            }
        }
    }

    private LocalDate lerData(String mensagem) {
        return lerData(mensagem, null);
    }

    private LocalDate lerData(String mensagem, LocalDate padrao) {
        while (true) {
            String texto = lerTexto(mensagem);
            if (texto.isBlank() && padrao != null) {
                return padrao;
            }
            try {
                return LocalDate.parse(texto, FORMATO_DATA);
            } catch (DateTimeParseException e) {
                System.out.println("Data inválida. Use o formato dd/MM/aaaa.");
            }
        }
    }
}