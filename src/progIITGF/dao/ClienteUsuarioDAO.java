package progIITGF.dao;

import progIITGF.pessoa.ClienteUsuario;

import java.util.List;

public class ClienteUsuarioDAO extends DAO<ClienteUsuario> {
        public void add(ClienteUsuario clienteUsuario) {
            if (clienteUsuario != null) {
                this.dados.add(clienteUsuario);
            } else {
                throw new IllegalArgumentException("Cliente usuario nao existe");
            }
        }
        public List<ClienteUsuario> getAll() {
            return this.dados;
        }
    }

