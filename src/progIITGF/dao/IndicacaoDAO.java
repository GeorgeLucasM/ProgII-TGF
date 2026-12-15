package progIITGF.dao;

import progIITGF.pessoa.Indicacao;

import java.util.List;

public class IndicacaoDAO extends DAO<Indicacao>{
    public void add(Indicacao indicacao) {
        if (indicacao != null) {
            this.dados.add(indicacao);
        } else {
            throw new IllegalArgumentException("Indicacao nao existe");
        }
    }
    public List<Indicacao> getAll() {
        return this.dados;
    }
}
