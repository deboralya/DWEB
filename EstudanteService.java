package service;

import dto.EstudanteDTO;
import model.Estudante;
import repository.EstudanteRepository;

public class EstudanteService {
    private EstudanteRepository repository;

    public EstudanteService(EstudanteRepository repository) {
        this.repository = repository;
    }

    public void cadastrar(EstudanteDTO dto) {
        if (repository.estaCheio()) {
            throw new RuntimeException("Limite de estudantes atingido!");
        }
        Estudante estudante = new Estudante(dto.getNome(), dto.getMatricula(), dto.getEndereco(), dto.getTelefone());
        repository.salvar(estudante);
    }

    public EstudanteDTO buscarPorMatricula(int matricula) {
        Estudante e = repository.buscarPorMatricula(matricula);
        if (e == null) return null;
        return new EstudanteDTO(e.getNome(), e.getMatricula(), e.getEndereco(), e.getTelefone());
    }

    public boolean matriculaExiste(int matricula) {
        return repository.buscarPorMatricula(matricula) != null;
    }

    public void editar(int matricula, String novoNome, String novoEndereco, String novoTelefone) {
        Estudante e = repository.buscarPorMatricula(matricula);
        if (e != null) {
        e.setNome(novoNome);
        e.setEndereco(novoEndereco);
        e.setTelefone(novoTelefone);
        }
    }

    public EstudanteDTO[] listarTodos() {
        Estudante[] estudantes = repository.buscarTodos();
        EstudanteDTO[] dtos = new EstudanteDTO[estudantes.length];
    for (int i = 0; i < estudantes.length; i++) {
        Estudante e = estudantes[i];
        dtos[i] = new EstudanteDTO(e.getNome(), e.getMatricula(), e.getEndereco(), e.getTelefone());
        }
    return dtos;
    }

    public boolean estaCheio() {
        return repository.estaCheio();
    }

    // Método interno para obter a entidade (usado pelo DisciplinaService)
    Estudante buscarEntidade(int matricula) {
        return repository.buscarPorMatricula(matricula);
    }
}