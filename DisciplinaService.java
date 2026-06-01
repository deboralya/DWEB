package service;

import dto.DisciplinaDTO;
import dto.EstudanteDTO;
import model.Disciplina;
import model.Estudante;
import repository.DisciplinaRepository;

public class DisciplinaService {
    private DisciplinaRepository repository;
    private EstudanteService estudanteService;

    public DisciplinaService(DisciplinaRepository repository, EstudanteService estudanteService) {
        this.repository = repository;
        this.estudanteService = estudanteService;
    }

    public void cadastrar(DisciplinaDTO dto) {
        if (repository.estaCheio()) {
            throw new RuntimeException("Limite de disciplinas atingido!");
        }
        Disciplina disciplina = new Disciplina(dto.getNome(), dto.getCodigo(), dto.getProfessor(), dto.getCapacidade());
        repository.salvar(disciplina);
    }

    public DisciplinaDTO buscarPorCodigo(int codigo) {
        Disciplina d = repository.buscarPorCodigo(codigo);
        if (d == null) return null;
        return converterParaDTO(d);
    }

    public boolean codigoExiste(int codigo) {
        return repository.buscarPorCodigo(codigo) != null;
    }

    public void editar(int codigo, String novoNome, String novoProfessor) {
        Disciplina d = repository.buscarPorCodigo(codigo);
        if (d != null) {
        d.setNome(novoNome);
        d.setProfessor(novoProfessor);
        }
    }

    public boolean matricularEstudante(int codigoDisciplina, int matriculaEstudante) {
        Disciplina disciplina = repository.buscarPorCodigo(codigoDisciplina);
        if (disciplina == null) return false;

        Estudante estudante = estudanteService.buscarEntidade(matriculaEstudante);
        if (estudante == null) return false;

        for (int i = 0; i < disciplina.getQtd(); i++) {
        if (disciplina.getAlunos()[i].getMatricula() == matriculaEstudante)
            return false;
        }

        if (disciplina.getQtd() >= disciplina.getAlunos().length)
    return false;

        disciplina.getAlunos()[disciplina.getQtd()] = estudante;
        disciplina.getNotas()[disciplina.getQtd()] = 0.0;
        disciplina.setQtd(disciplina.getQtd() + 1);
    return true;
    }

    public DisciplinaDTO[] listarTodas() {
        Disciplina[] disciplinas = repository.buscarTodos();
        DisciplinaDTO[] dtos = new DisciplinaDTO[disciplinas.length];
    for (int i = 0; i < disciplinas.length; i++) {
        dtos[i] = converterParaDTO(disciplinas[i]);
        }
    return dtos;
    }

    public boolean estaCheio() {
        return repository.estaCheio();
    }

    private DisciplinaDTO converterParaDTO(Disciplina d) {
        DisciplinaDTO dto = new DisciplinaDTO(d.getNome(), d.getCodigo(),
    d.getProfessor(), d.getAlunos().length);
        dto.setQtdAlunos(d.getQtd());
        EstudanteDTO[] alunosDTO = new EstudanteDTO[d.getQtd()];
    for (int i = 0; i < d.getQtd(); i++) {
        Estudante e = d.getAlunos()[i];
        alunosDTO[i] = new EstudanteDTO(e.getNome(), e.getMatricula(), e.getEndereco(), e.getTelefone());
        }
        dto.setAlunosMatriculados(alunosDTO);
    return dto;
    }
}