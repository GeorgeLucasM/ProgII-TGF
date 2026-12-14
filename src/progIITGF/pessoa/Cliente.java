package progIITGF.pessoa;

import java.util.List;

public abstract class Cliente extends Pessoa {
    private String email;
    private String sexoAnal;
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

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getSexo() {
        return sexo;
    }

    public void setSexo(String sexo) {
        this.sexo = sexo;
    }

    public String getEstadoCivil() {
        return estadoCivil;
    }

    public void setEstadoCivil(String estadoCivil) {
        this.estadoCivil = estadoCivil;
    }

    public String getProfissao() {
        return profissao;
    }

    public void setProfissao(String profissao) {
        this.profissao = profissao;
    }
}
