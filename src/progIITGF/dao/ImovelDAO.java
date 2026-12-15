package progIITGF.dao;

import progIITGF.imovel.Imovel;

import java.util.List;

public class ImovelDAO extends DAO<Imovel> {
    public void add(Imovel imovel) {
        if (imovel != null) {
            this.dados.add(imovel);
        } else {
            throw new IllegalArgumentException("indicacao nao existe");
        }
    }
    public List<Imovel> getAll() {
        return this.dados;
    }
}
