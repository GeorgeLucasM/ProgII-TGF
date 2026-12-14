package progIITGF.pessoa;

import progIITGF.imovel.Imovel;

import java.util.ArrayList;
import java.util.List;

public class ClienteProprietario extends Cliente {
    public List<Imovel> imoveis;

    public ClienteProprietario(String email, String sexo, String estadoCivil, String profissao, String cpf, String nome, List<String> telefone, List<Imovel> imoveis) {
        super(email, sexo, estadoCivil, profissao, cpf, nome, telefone);
        this.imoveis = new ArrayList<>();
    }
    public void adicionarImovel(Imovel imoveis){
        if(imoveis != null){
            imoveis.adicionarProprietario(this);
        }
    }
    public void adicionarImovelInterno(Imovel imovel) {
        if (!imoveis.contains(imovel)) {
            imoveis.add(imovel);
        }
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
