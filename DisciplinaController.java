package controller;

import dto.DisciplinaDTO;
import service.DisciplinaService;
import util.PrinterService;
import util.ReaderService;

public class DisciplinaController {
    private DisciplinaService service;
    private PrinterService printer;
    private ReaderService reader;

    public DisciplinaController(DisciplinaService service, PrinterService printer, ReaderService reader) {
        this.service = service;
        this.printer = printer;
        this.reader = reader;
    }

    public void cadastrar() {
        printer.print("Nome da disciplina: ");
        String nome = reader.readLine();
        printer.print("Código: ");
        int codigo = reader.readInt();

        if (service.codigoExiste(codigo)) {
            printer.println("Código já cadastrado!");
            return;
        }

        printer.print("Professor: ");
        String professor = reader.readLine();
        printer.print("Capacidade: ");
        int capacidade = reader.readInt();

        try {
            DisciplinaDTO dto = new DisciplinaDTO(nome, codigo, professor, capacidade);
            service.cadastrar(dto);
            printer.println("Disciplina cadastrada com sucesso!");
        } catch (RuntimeException e) {
            printer.println(e.getMessage());
        }
    }

    public void editar() {
        printer.print("Código da disciplina a editar: ");
        int codigo = reader.readInt();

        if (!service.codigoExiste(codigo)) {
            printer.println("Disciplina não encontrada!");
            return;
        }

        printer.print("Novo nome: ");
        String novoNome = reader.readLine();
        printer.print("Novo professor: ");
        String novoProfessor = reader.readLine();

        service.editar(codigo, novoNome, novoProfessor);
        printer.println("Disciplina editada com sucesso!");
    }

    public void matricularEstudante() {
        printer.print("Matrícula do estudante: ");
        int mat = reader.readInt();
        printer.print("Código da disciplina: ");
        int cod = reader.readInt();

        if (service.matricularEstudante(cod, mat)) {
            printer.println("Estudante matriculado com sucesso!");
        } else {
            printer.println("Não foi possível matricular. Verifique se o estudante ou disciplina existem, se o estudante já está matriculado ou se a disciplina está cheia.");
        }
    }

    public void listar() {
        DisciplinaDTO[] disciplinas = service.listarTodas();
        if (disciplinas.length == 0) {
            printer.println("Nenhuma disciplina cadastrada.");
        } else {
            for (DisciplinaDTO d : disciplinas) {
                printer.println("\nNome: " + d.getNome() + " Código: " + d.getCodigo() + " Professor: " + d.getProfessor() + " Vagas: " + d.getQtdAlunos() + "/" + d.getCapacidade());
            if (d.getQtdAlunos() == 0) {
                    printer.println("  Sem alunos matriculados");
            } else {
                    printer.println("  Alunos matriculados:");
            for (int i = 0; i < d.getQtdAlunos(); i++) {
                printer.println("    - " + d.getAlunosMatriculados()[i].getNome() + " (Matrícula: " + d.getAlunosMatriculados()[i].getMatricula() + ")");
                    }
                }
            }
        }
    }
}