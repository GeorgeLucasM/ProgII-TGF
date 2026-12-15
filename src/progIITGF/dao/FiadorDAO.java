package progIITGF.dao;

import progIITGF.pessoa.Fiador;

import java.util.List;

public class FiadorDAO extends  DAO<Fiador>{
    public void add(Fiador fiador) {
        if (fiador != null) {
            this.dados.add(fiador);
        } else {
            throw new IllegalArgumentException("Fiador nao existe");
        }
    }
    public List<Fiador> getAll() {
        return this.dados;
    }
}

