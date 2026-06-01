package repository;

import model.Disciplina;

public class DisciplinaRepository {
    private Disciplina[] disciplinas;
    private int qtd;

    public DisciplinaRepository() {
        this.disciplinas = new Disciplina[100];
        this.qtd = 0;
    }

    public void salvar(Disciplina disciplina) {
        if (qtd < disciplinas.length) {
            disciplinas[qtd] = disciplina;
            qtd++;
        }
    }

    public Disciplina buscarPorCodigo(int codigo) {
        for (int i = 0; i < qtd; i++) {
            if (disciplinas[i].getCodigo() == codigo)
        return disciplinas[i];
        }
        return null;
    }

    public Disciplina[] buscarTodos() {
        Disciplina[] resultado = new Disciplina[qtd];
        System.arraycopy(disciplinas, 0, resultado, 0, qtd);
        return resultado;
    }

    public boolean estaCheio() {
        return qtd >= disciplinas.length;
    }

    public int getQuantidade() {
        return qtd;
    }
}