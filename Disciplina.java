package model;

public class Disciplina {
    private String nome;
    private int codigo;
    private String professor;
    private Estudante[] alunos;
    private double[] notas;
    private int qtd;

    public Disciplina(String nome, int codigo, String professor, int capacidade) {
        this.nome = nome;
        this.codigo = codigo;
        this.professor = professor;
        this.alunos = new Estudante[capacidade];
        this.notas = new double[capacidade];
        this.qtd = 0;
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
    
    public Estudante[] getAlunos() {
        return alunos; }
    
    public double[] getNotas() {
        return notas; }
    
    public int getQtd() {
        return qtd; }
    
    public void setQtd(int qtd) {
        this.qtd = qtd; }
}