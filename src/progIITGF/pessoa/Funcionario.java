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
    private String senhaHash;

    public Funcionario(String cpf, String nome, List<String> telefone, String telefoneResidencial, String telefoneContato, String telefoneCelular, LocalDate dataIngresso, String cargo, double salarioBase, double percentualComissao, String usuario, String senhaHash) {
        super(cpf, nome, telefone);
        this.telefoneResidencial = telefoneResidencial;
        this.telefoneContato = telefoneContato;
        this.telefoneCelular = telefoneCelular;
        this.dataIngresso = dataIngresso;
        this.cargo = cargo;
        this.salarioBase = salarioBase;
        this.percentualComissao = percentualComissao;
        this.usuario = usuario;
        this.senhaHash = senhaHash;
    }

}
