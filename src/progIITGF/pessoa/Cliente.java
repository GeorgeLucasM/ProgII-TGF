package ProgIITGF.Pessoa;

import java.util.List;

public abstract class Cliente extends Pessoa {
    private String email;
    private String sexo;
    private String estadoCivil;
    private String profissao;

    public Cliente(String email,String sexo,String estadoCivil,String profissao, String cpf, String nome, List<String> telefone) {
        super(cpf,nome,telefone);
        this.email = email;
        this.sexo= sexo;
        this.estadoCivil= estadoCivil;
        this.profissao= profissao;
    }
    public String dadosCliente(){
        return "Cliente{"+
                "Email="+ email + '\''+
                "Sexo="+ sexo + '\''+
                "Estado Civil="+ estadoCivil +'\''+
                "Profissão="+ profissao +
                '}';

    }
}
