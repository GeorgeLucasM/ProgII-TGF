package progIITGF.imovel;

import java.time.LocalDate;

public abstract class Imovel {
    protected CategoriaImovel categoria;
    protected int id;
    protected LocalDate dataConstrucao;
    protected Double area;
    protected Double valorSugerido;
    protected LocalDate dataAnuncio;
    //protected TipoTransacao finalidade;
    protected CondicaoImovel status;

    public Imovel(CategoriaImovel categoria, int id, LocalDate dataConstrucao, Double area, Double valorSugerido, LocalDate dataAnuncio, CondicaoImovel status) {
        this.categoria = categoria;
        this.id = id;
        this.dataConstrucao = dataConstrucao;
        this.area = area;
        this.valorSugerido = valorSugerido;
        this.dataAnuncio = dataAnuncio;
        this.status = status;
    }

    public abstract Boolean estaDisponivel();

    public void atualizarStatus(CondicaoImovel s){}

    public abstract void getEndereco();

    public abstract String exibirDetalhes();
}
