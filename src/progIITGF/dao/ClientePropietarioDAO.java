package progIITGF.dao;

import progIITGF.pessoa.ClienteProprietario;

import java.util.List;

public class ClientePropietarioDAO extends DAO<ClienteProprietario>{
    public void add(ClienteProprietario proprietario) {
        if (proprietario != null) {
            this.dados.add(proprietario);
        } else {
            throw new IllegalArgumentException("Cliente propietario nao existe");
        }
    }
    public List<ClienteProprietario> getAll() {
        return this.dados;
    }
}

