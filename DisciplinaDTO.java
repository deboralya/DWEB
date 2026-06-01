package dto;

public class DisciplinaDTO {
    private String nome;
    private int codigo;
    private String professor;
    private int capacidade;
    private EstudanteDTO[] alunosMatriculados;
    private int qtdAlunos;

    public DisciplinaDTO(String nome, int codigo, String professor, int capacidade) {
        this.nome = nome;
        this.codigo = codigo;
        this.professor = professor;
        this.capacidade = capacidade;
        this.alunosMatriculados = new EstudanteDTO[capacidade];
        this.qtdAlunos = 0;
    }

    public String getNome() {
        return nome; }
    
        public void setNome(String nome) {
        this.nome = nome; }
    
        public int getCodigo() {
        return codigo; }
    
        public void setCodigo(int codigo) {
            this.codigo = codigo; }
    
        public String getProfessor() {
            return professor; }
    
        public void setProfessor(String professor) {
            this.professor = professor; }
    
        public int getCapacidade() {
            return capacidade; }
    
        public void setCapacidade(int capacidade) {
            this.capacidade = capacidade; }
    
        public EstudanteDTO[] getAlunosMatriculados() {
            return alunosMatriculados; }
    
        public void setAlunosMatriculados(EstudanteDTO[] alunos) {
            this.alunosMatriculados = alunos; }
    
        public int getQtdAlunos() {
            return qtdAlunos; }
    
        public void setQtdAlunos(int qtd) {
            this.qtdAlunos = qtd; }
}