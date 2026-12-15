package progIITGF.dao;

import progIITGF.pessoa.Funcionario;

import java.util.List;

public class FuncionarioDAO extends DAO<Funcionario>{
    public void add(Funcionario funcionario) {
        if (funcionario != null) {
            this.dados.add(funcionario);
        } else {
            throw new IllegalArgumentException("Funcionario nao existe");
        }
    }
    public List<Funcionario> getAll() {
        return this.dados;
    }
}
