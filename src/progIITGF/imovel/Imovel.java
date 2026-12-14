package progIITGF.imovel;

import progIITGF.pessoa.ClienteProprietario;
import progIITGF.pessoa.TipoTransacao;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public abstract class Imovel {
    protected CategoriaImovel categoria;
    protected int id;
    protected LocalDate dataConstrucao;
    protected Double area;
    protected Double valorSugerido;
    protected LocalDate dataAnuncio;
    protected TipoTransacao finalidade;
    protected CondicaoImovel status;
    protected List<ClienteProprietario> proprietarios = new ArrayList<>();

    public Imovel(CategoriaImovel categoria, int id, LocalDate dataConstrucao, Double area, Double valorSugerido, LocalDate dataAnuncio, CondicaoImovel status,List<ClienteProprietario> proprietariosIniciais) {
        this.categoria = categoria;
        this.id = id;
        this.dataConstrucao = dataConstrucao;
        this.area = area;
        this.valorSugerido = valorSugerido;
        this.dataAnuncio = dataAnuncio;
        this.status = status;
        if (proprietariosIniciais == null || proprietariosIniciais.isEmpty()) {
            throw new IllegalArgumentException("Todo imóvel precisa ter pelo menos um proprietário.");
        }
        for (ClienteProprietario p : proprietariosIniciais) {
            adicionarProprietario(p);
        }
    }

    public void adicionarProprietario(ClienteProprietario proprietario) {
        if (proprietario != null && !proprietarios.contains(proprietario)) {
            proprietarios.add(proprietario);
            proprietario.adicionarImovelInterno(this);
        }
    }

    public List<ClienteProprietario> getProprietarios() {
        return proprietarios;
    }

    public abstract Boolean estaDisponivel();

    public void atualizarStatus(CondicaoImovel s){}

    public abstract void getEndereco();

    public abstract String exibirDetalhes();
}
