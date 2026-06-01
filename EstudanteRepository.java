package repository;

import model.Estudante;

public class EstudanteRepository {
    private Estudante[] estudantes;
    private int qtd;

    public EstudanteRepository() {
        this.estudantes = new Estudante[100];
        this.qtd = 0;
    }

    public void salvar(Estudante estudante) {
        if (qtd < estudantes.length) {
            estudantes[qtd] = estudante;
            qtd++;
        }
    }

    public Estudante buscarPorMatricula(int matricula) {
        for (int i = 0; i < qtd; i++) {
            if (estudantes[i].getMatricula() == matricula)
        return estudantes[i];
        }
        return null;
    }

    public Estudante[] buscarTodos() {
        Estudante[] resultado = new Estudante[qtd];
        System.arraycopy(estudantes, 0, resultado, 0, qtd);
        return resultado;
    }

    public boolean estaCheio() {
        return qtd >= estudantes.length;
    }

    public int getQuantidade() {
        return qtd;
    }
}