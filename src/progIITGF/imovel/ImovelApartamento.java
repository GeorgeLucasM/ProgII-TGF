package progIITGF.imovel;

import java.time.LocalDate;
import java.util.List;
import progIITGF.pessoa.TipoTransacao;

public class ImovelApartamento extends ImovelCasa{
    private Integer andar;
    private Double valorCondominio;
    private Boolean possuiPortaria24h;

    public ImovelApartamento(CategoriaImovel categoria, int id, LocalDate dataConstrucao, Double area, Double valorSugerido, LocalDate dataAnuncio, CondicaoImovel status, List proprietariosIniciais, int qtdQuartos, int qtdSuites, int qtdSalasJantar, int qtdSalaEstar, int qtdVagaGaragem, Boolean possuiArmarioEmbutido, String descricao, Double area1, Integer andar, Double valorCondominio, Boolean possuiPortaria24h) {
        super(CategoriaImovel.APARTAMENTO, id, dataConstrucao, area, valorSugerido, dataAnuncio, status, proprietariosIniciais, qtdQuartos, qtdSuites, qtdSalasJantar, qtdSalaEstar, qtdVagaGaragem, possuiArmarioEmbutido, descricao, area1);
        this.andar = andar;
        this.valorCondominio = valorCondominio;
        this.possuiPortaria24h = possuiPortaria24h;
    }
    public double calcularCustoMensal() {
        if (finalidade == TipoTransacao.LOCACAO) {
            return valorSugerido + valorCondominio;
        }
        return valorCondominio;
    }
    public Integer getAndar() {
        return andar;
    }

    public void setAndar(Integer andar) {
        this.andar = andar;
    }

    public Double getValorCondominio() {
        return valorCondominio;
    }

    public void setValorCondominio(Double valorCondominio) {
        this.valorCondominio = valorCondominio;
    }

    public Boolean getPossuiPortaria24h() {
        return possuiPortaria24h;
    }

    public void setPossuiPortaria24h(Boolean possuiPortaria24h) {
        this.possuiPortaria24h = possuiPortaria24h;
    }

    @Override
    public String exibirDetalhes() {
        String portaria = possuiPortaria24h ? "Sim" : "Não";
        return "ImovelApartamento " +
                "qtdQuartos: " + qtdQuartos + "\n" +
                ", qtdSuites: " + qtdSuites + "\n" +
                ", qtdSalasJantar: " + qtdSalasJantar + "\n" +
                " qtdSalaEstar: " + qtdSalaEstar + "\n" +
                " qtdVagaGaragem: " + qtdVagaGaragem + "\n" +
                " possuiArmarioEmbutido: " + possuiArmarioEmbutido + "\n" +
                " descricao: '" + descricao + '\n' +
                " area: " + area + "\n" +
                " categoria: " + categoria + "\n" +
                " id: " + id + "\n" +
                " dataConstrucao: " + dataConstrucao + "\n" +
                " area: " + area + "\n" +
                " valorSugerido: " + valorSugerido + "\n" +
                " dataAnuncio: " + dataAnuncio + "\n" +
                " status: " + status + "\n" +
                " andar: " + this.andar + "\n" +
                " Valor do condominio: R$" + this.valorCondominio +  "\n" +
                " Possui portaria: " + this.possuiPortaria24h +"}";
    };
}
