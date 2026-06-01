import controller.DisciplinaController;
import controller.EstudanteController;
import repository.DisciplinaRepository;
import repository.EstudanteRepository;
import service.DisciplinaService;
import service.EstudanteService;
import util.PrinterService;
import util.ReaderService;

public class Main {
    public static void main(String[] args) {
        // Inicializa dependências
        PrinterService printer = new PrinterService();
        ReaderService reader = new ReaderService();

        EstudanteRepository estudanteRepository = new EstudanteRepository();
        DisciplinaRepository disciplinaRepository = new DisciplinaRepository();

        EstudanteService estudanteService = new EstudanteService(estudanteRepository);
        DisciplinaService disciplinaService = new DisciplinaService(disciplinaRepository, estudanteService);

        EstudanteController estudanteController = new EstudanteController(estudanteService, printer, reader);
        DisciplinaController disciplinaController = new DisciplinaController(disciplinaService, printer, reader);

        int opcao;
        do {
            mostrarMenu(printer);
            opcao = reader.readInt();

        switch (opcao) {
            case 1:
        disciplinaController.cadastrar();
        break;
            case 2:
        estudanteController.cadastrar();
        break;
            case 3:
        disciplinaController.matricularEstudante();
        break;
            case 4:
        listarTudo(printer, disciplinaController, estudanteController);
        break;
            case 5:
        disciplinaController.editar();
        break;
            case 6:
        estudanteController.editar();
        break;
            case 7:
        printer.println("Encerrando...");
        break;
    default:
                    printer.println("Opção inválida!");
            }
        } while (opcao != 7);

        reader.close();
    }

    private static void mostrarMenu(PrinterService printer) {
        printer.println("\n MENU ");
        printer.println("1 - Cadastrar Disciplina");
        printer.println("2 - Cadastrar Estudante");
        printer.println("3 - Inserir estudante na disciplina");
        printer.println("4 - Listar");
        printer.println("5 - Editar Disciplina");
        printer.println("6 - Editar Estudante");
        printer.println("7 - Sair");
        printer.print("Escolha: ");
    }

    private static void listarTudo(PrinterService printer,
            DisciplinaController disciplinaController,
            EstudanteController estudanteController) {
        printer.println("\n DISCIPLINAS ");
        disciplinaController.listar();
        printer.println("\n ESTUDANTES ");
        estudanteController.listar();
    }
}