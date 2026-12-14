package progIITGF.pessoa;

import java.util.List;

public abstract class Pessoa {
    private String cpf;
    private String nome;
    private List<String> telefone;

    public Pessoa(String cpf, String nome, List<String> telefone) {
        this.cpf = cpf;
        this.nome = nome;
        this.telefone = telefone;
    }

    public String getNome() {
        return nome;
    }

    public String getCpf() {
        return cpf;
    }

    public List<String> getTelefone() {
        return telefone;
    }

    public String dadosPessoa(){
        return "Pessoa{" +
                "cpf='" + cpf + '\'' +
                ", nome='" + nome + '\'' +
                ", telefone=" + telefone +
                '}';
    }
}
