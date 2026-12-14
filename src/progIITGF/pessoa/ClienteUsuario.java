package progIITGF.pessoa;

import java.util.ArrayList;
import java.util.List;

public class ClienteUsuario extends Cliente{
    private List<Fiador> fiadores = new ArrayList<>();
    private List<Indicacao> indicacoes = new ArrayList<>();

    public ClienteUsuario(String email, String sexo, String estadoCivil, String profissao, String cpf, String nome, List<String> telefone) {
        super(email, sexo, estadoCivil, profissao, cpf, nome, telefone);
    }

    public void adicionarFiador(Fiador fiador){
        if(fiador != null){
         fiadores.add(fiador);
        }
    }
    public void adicionarIndicacao(Indicacao indicacao){
        if(indicacao != null){
            indicacoes.add(indicacao);
        }
    }
    public boolean validarIndicacaoEFiador(){
        return indicacoes.size() >=2 && fiadores.size() >= 1;
    }

    public List<Fiador> getFiadores() {
        return fiadores;
    }

    public List<Indicacao> getIndicacoes() {
        return indicacoes;
    }

    @Override
    public String toString() {
        return "ClienteUsuario" + "fiadores:" + fiadores + ", indicacoes: " + indicacoes;
    }
}
