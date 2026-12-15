package progIITGF.pessoa;

import progIITGF.imovel.Imovel;

import java.util.ArrayList;
import java.util.List;

public class Imobiliaria<T> {
    private String nome;
    private String cnpj;
    private List<Imovel> imoveis;
    private List<Transacao> transacoes;
    private List<Pessoa> pessoas;

    public Imobiliaria(String nome, String cnpj){
        this.nome = nome;
        this.cnpj = cnpj;
        this.imoveis = new ArrayList<>();
        this.pessoas = new ArrayList<>();
        this.transacoes = new ArrayList<>();
    }

    public void cadastrarImovel(Imovel i) {
        if (buscarImovelPorId(i.getId()) != null) {
            throw new IllegalArgumentException("Já existe um imóvel com o ID " + i.getId());
        }
        imoveis.add(i);
        for (ClienteProprietario p : i.getProprietarios()) {
            if (!pessoas.contains(p)) {
                pessoas.add(p);
            }
        }
    }

    public void cadastrarCliente(Cliente c) {
        if (c != null && !pessoas.contains(c)) {
            pessoas.add(c);
        }
    }

    public void cadastrarFuncionario(Funcionario f) {
        if (f != null && !pessoas.contains(f)) {
            pessoas.add(f);
        }
    }

    public void registrarTransacao(Transacao t) {
        if (!t.isFinalizada()) {
            t.finalizarTransacao();
        }
        transacoes.add(t);
    }

    public List<Imovel> buscarPorBairro(String b) {
        List<Imovel> resultado = new ArrayList<>();
        if (b == null || b.trim().isEmpty()) {
            return resultado;
        }
        String busca = b.trim().toLowerCase();
        for (Imovel imovel : imoveis) {
            if (imovel.getEndereco().getBairro().toLowerCase().contains(busca)) {
                resultado.add(imovel);
            }
        }
        return resultado;
    }

    public Imovel buscarImovelPorId(int id) {
        for (Imovel imovel : imoveis) {
            if (imovel.getId() == id) {
                return imovel;
            }
        }
        return null;
    }

    public List<Imovel> buscarDisponiveis(TipoTransacao t) {
        List<Imovel> resultado = new ArrayList<>();
        for (Imovel imovel : imoveis) {
            if (imovel.estaDisponivel() && imovel.getFinalidade() == t) {
                resultado.add(imovel);
            }
        }
        return resultado;
    }

    public int gerarProximoIdImovel() {
        int maior = 0;
        for (Imovel imovel : imoveis) {
            if (imovel.getId() > maior) {
                maior = imovel.getId();
            }
        }
        return maior + 1;
    }

    public Funcionario autenticarFuncionario(String usuario, String senha) {
        for (Funcionario f : getFuncionarios()) {
            if (f.autenticar(usuario, senha)) {
                return f;
            }
        }
        return null;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCnpj() {
        return cnpj;
    }

    public void setCnpj(String cnpj) {
        this.cnpj = cnpj;
    }

    public List<Imovel> getImoveis() {
        return imoveis;
    }

    public List<Pessoa> getPessoas() {
        return pessoas;
    }

    public List<ClienteProprietario> getProprietarios() {
        List<ClienteProprietario> lista = new ArrayList<>();
        for (Pessoa p : pessoas) {
            if (p instanceof ClienteProprietario) {
                lista.add((ClienteProprietario) p);
            }
        }
        return lista;
    }

    public List<ClienteUsuario> getClientesUsuarios() {
        List<ClienteUsuario> lista = new ArrayList<>();
        for (Pessoa p : pessoas) {
            if (p instanceof ClienteUsuario) {
                lista.add((ClienteUsuario) p);
            }
        }
        return lista;
    }

    public List<Funcionario> getFuncionarios() {
        List<Funcionario> lista = new ArrayList<>();
        for (Pessoa p : pessoas) {
            if (p instanceof Funcionario) {
                lista.add((Funcionario) p);
            }
        }
        return lista;
    }

    public List<Transacao> getTransacoes() {
        return transacoes;
    }
}


}

