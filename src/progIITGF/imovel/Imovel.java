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

    public abstract Boolean estaDisponivel();

    public void atualizarStatus(CondicaoImovel s){}

    public abstract void getEndereco();

    //public abstract String exibirDetalhes();
}
