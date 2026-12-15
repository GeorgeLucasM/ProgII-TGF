package progIITGF.dao;

import progIITGF.pessoa.Transacao;

import java.util.List;

public class TransacaoDAO extends DAO<Transacao> {
    public void add(Transacao transacao) {
        if (transacao != null) {
            this.dados.add(transacao);
        } else {
            throw new IllegalArgumentException("Transacao nao existe");
        }
    }
    public List<Transacao> getAll() {
        return this.dados;
    }
}
