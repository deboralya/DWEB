package model;

public class Estudante {
    private String nome;
    private int matricula;
    private String endereco;
    private String telefone;

    public Estudante(String nome, int matricula, String endereco, String telefone) {
        this.nome = nome;
        this.matricula = matricula;
        this.endereco = endereco;
        this.telefone = telefone;
    }

    public String getNome() {
        return nome; }
    
    public void setNome(String nome) {
        this.nome = nome; }
    
    public int getMatricula() {
        return matricula; }
    
    public void setMatricula(int matricula) {
        this.matricula = matricula; }
    
    public String getEndereco() {
        return endereco; }
    
    public void setEndereco(String endereco) {
        this.endereco = endereco; 
    }
    
    public String getTelefone() {
        return telefone; }
    
    public void setTelefone(String telefone) {
        this.telefone = telefone; }
}