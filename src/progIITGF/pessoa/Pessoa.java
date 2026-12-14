package progIITGF.pessoa;

import java.util.ArrayList;
import java.util.List;

public abstract class Pessoa {
    private String cpf;
    private String nome;
    private List<String> telefones;
    private Endereco endereco;

    public Pessoa(String cpf, String nome, List<String> telefones) {
        this.cpf = cpf;
        this.nome = nome;
        this.telefones = new ArrayList<>();
        if (this.telefones != null) {
            for (String t : this.telefones) {
                if (t != null && !t.trim().isEmpty()) {
                    this.telefones.add(t.trim());
                }
            }
        }
    }

    public String getNome() {
        return nome;
    }

    public String getCpf() {
        return cpf;
    }

    public List<String> getTelefones() {
        return telefones;
    }

    public String dadosPessoa(){
        return "Pessoa{" +
                "cpf='" + cpf + '\'' +
                ", nome='" + nome + '\'' +
                ", telefone=" + telefones +
                '}';
    }
}
