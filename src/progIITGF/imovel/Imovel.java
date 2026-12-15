package progIITGF.imovel;

import progIITGF.pessoa.ClienteProprietario;
import progIITGF.pessoa.Endereco;
import progIITGF.pessoa.TipoTransacao;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public abstract class Imovel {
    protected Endereco endereco;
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

    public CategoriaImovel getCategoria() {
        return categoria;
    }

    public void setCategoria(CategoriaImovel categoria) {
        this.categoria = categoria;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public LocalDate getDataConstrucao() {
        return dataConstrucao;
    }

    public void setDataConstrucao(LocalDate dataConstrucao) {
        this.dataConstrucao = dataConstrucao;
    }

    public Double getArea() {
        return area;
    }

    public void setArea(Double area) {
        this.area = area;
    }

    public Double getValorSugerido() {
        return valorSugerido;
    }

    public void setValorSugerido(Double valorSugerido) {
        this.valorSugerido = valorSugerido;
    }

    public LocalDate getDataAnuncio() {
        return dataAnuncio;
    }

    public void setDataAnuncio(LocalDate dataAnuncio) {
        this.dataAnuncio = dataAnuncio;
    }

    public TipoTransacao getFinalidade() {
        return finalidade;
    }

    public void setFinalidade(TipoTransacao finalidade) {
        this.finalidade = finalidade;
    }

    public CondicaoImovel getStatus() {
        return status;
    }

    public void setStatus(CondicaoImovel status) {
        this.status = status;
    }

    public void setProprietarios(List<ClienteProprietario> proprietarios) {
        this.proprietarios = proprietarios;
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

    public Boolean estaDisponivel(){
        return status == CondicaoImovel.DISPONIVEL;
    };

    public void atualizarStatus(CondicaoImovel s){}

    public Endereco getEndereco(){
        return this.endereco;
    }


    public abstract String exibirDetalhes();
}
