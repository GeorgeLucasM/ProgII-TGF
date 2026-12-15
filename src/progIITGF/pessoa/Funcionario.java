package progIITGF.pessoa;

import java.time.LocalDate;
import java.util.List;

public class Funcionario extends Pessoa {
    private String telefoneResidencial;
    private String telefoneContato;
    private String telefoneCelular;
    private LocalDate dataIngresso;
    private String cargo;
    private double salarioBase;
    private double percentualComissao;
    private String usuario;
    private int senhaHash;

    public Funcionario(String cpf, String nome, List<String> telefone, String telefoneResidencial, String telefoneContato, String telefoneCelular, LocalDate dataIngresso, String cargo, double salarioBase, double percentualComissao, String usuario, String senha) {
        super(cpf, nome, telefone);
        this.telefoneResidencial = telefoneResidencial;
        this.telefoneContato = telefoneContato;
        this.telefoneCelular = telefoneCelular;
        this.dataIngresso = dataIngresso;
        this.cargo = cargo;
        this.salarioBase = salarioBase;
        this.percentualComissao = percentualComissao;
        this.usuario = usuario;
        this.senhaHash = gerarHashSenha(senha);
    }

    public Boolean autenticar(String u, String s){
        if (u == null || s == null) {
            return false;
        }
        return usuario.equals(u.trim()) && senhaHash == gerarHashSenha(s);
    }

    private int gerarHashSenha(String senha) {
        return senha.hashCode();
    }

    public String getTelefoneResidencial() {
        return telefoneResidencial;
    }

    public void setTelefoneResidencial(String telefoneResidencial) {
        this.telefoneResidencial = telefoneResidencial;
    }

    public String getTelefoneContato() {
        return telefoneContato;
    }

    public void setTelefoneContato(String telefoneContato) {
        this.telefoneContato = telefoneContato;
    }

    public String getTelefoneCelular() {
        return telefoneCelular;
    }

    public void setTelefoneCelular(String telefoneCelular) {
        this.telefoneCelular = telefoneCelular;
    }

    public LocalDate getDataIngresso() {
        return dataIngresso;
    }

    public void setDataIngresso(LocalDate dataIngresso) {
        this.dataIngresso = dataIngresso;
    }

    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    public double getSalarioBase() {
        return salarioBase;
    }

    public void setSalarioBase(double salarioBase) {
        this.salarioBase = salarioBase;
    }

    public double getPercentualComissao() {
        return percentualComissao;
    }

    public void setPercentualComissao(double percentualComissao) {
        this.percentualComissao = percentualComissao;
    }

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public int getSenhaHash() {
        return senhaHash;
    }

    public void setSenhaHash(int senhaHash) {
        this.senhaHash = senhaHash;
    }

    public void exibirResumoFuncionario(){
        System.out.println("Nome do funcionário: "+ this.usuario + "\n" +
        "Cargo: "+ this.cargo + "\n" +
        "Salário base: "+ this.salarioBase + "\n" +
        "Percentual de comissão: "+ this.percentualComissao + "\n" +
        "Data de Ingresso: "+ this.dataIngresso + "\n" +
        "Telefone Residencial: " + this.telefoneResidencial + "\n" +
        "Telefone Celular: "+ this.telefoneCelular+ "\n" +
        "Telefone de Contato: " + this.telefoneContato + "\n" +
        "Senha: " + this.senhaHash);
    }
}
