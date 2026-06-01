package controller;

import dto.EstudanteDTO;
import service.EstudanteService;
import util.PrinterService;
import util.ReaderService;

public class EstudanteController {
    private EstudanteService service;
    private PrinterService printer;
    private ReaderService reader;

    public EstudanteController(EstudanteService service, PrinterService printer, ReaderService reader) {
        this.service = service;
        this.printer = printer;
        this.reader = reader;
    }

    public void cadastrar() {
        printer.print("Nome: ");
        String nome = reader.readLine();
        printer.print("Matrícula: ");
        int matricula = reader.readInt();

        if (service.matriculaExiste(matricula)) {
            printer.println("Matrícula já cadastrada!");
            return;
        }

        printer.print("Endereço: ");
        String endereco = reader.readLine();
        printer.print("Telefone: ");
        String telefone = reader.readLine();

        try {
            EstudanteDTO dto = new EstudanteDTO(nome, matricula, endereco, telefone);
            service.cadastrar(dto);
            printer.println("Estudante cadastrado com sucesso!");
        } catch (RuntimeException e) {
            printer.println(e.getMessage());
        }
    }

    public void editar() {
        printer.print("Matrícula do estudante a editar: ");
        int matricula = reader.readInt();

        if (!service.matriculaExiste(matricula)) {
            printer.println("Estudante não encontrado!");
            return;
        }

        printer.print("Novo nome: ");
        String novoNome = reader.readLine();
        printer.print("Novo endereço: ");
        String novoEndereco = reader.readLine();
        printer.print("Novo telefone: ");
        String novoTelefone = reader.readLine();

        service.editar(matricula, novoNome, novoEndereco, novoTelefone);
        printer.println("Estudante editado com sucesso!");
    }

    public void listar() {
        EstudanteDTO[] estudantes = service.listarTodos();
        if (estudantes.length == 0) {
            printer.println("Nenhum estudante cadastrado.");
        } else {
            for (EstudanteDTO e : estudantes) {
            printer.println("Nome: " + e.getNome() + " Matrícula: " + e.getMatricula() + " Endereço: " + e.getEndereco() + " Telefone: " + e.getTelefone());
            }
        }
    }
}