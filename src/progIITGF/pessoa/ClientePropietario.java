package progIITGF.pessoa;

import progIITGF.imovel.Imovel;

import java.util.List;

public class ClientePropietario extends Cliente {
    public List<Imovel> imoveis;

    public ClientePropietario(String email, String sexo, String estadoCivil, String profissao, String cpf, String nome, List<String> telefone, List<Imovel> imoveis) {
        super(email, sexo, estadoCivil, profissao, cpf, nome, telefone);
        this.imoveis = imoveis;
    }

    public String dadosPropietario(){
        return "Propietario{" +
            "imoveis=" + imoveis +
            '}';
    }

    public List<Imovel> getImoveis() {
        return imoveis;
    }
}
