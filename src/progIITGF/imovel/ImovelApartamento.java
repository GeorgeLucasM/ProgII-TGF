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
        String armario = "Não";
        if (Boolean.TRUE.equals(possuiArmarioEmbutido)) {
            armario = "Sim";
        }
        String portaria = "Não";
        if (Boolean.TRUE.equals(possuiPortaria24h)) {
            portaria = "Sim";
        }
        return "===== Apartamento =====" + "\n"
                + "ID: " + id + "\n"
                + "Categoria: " + categoria + "\n"
                + "Finalidade: " + finalidade + "\n"
                + "Status: " + status + "\n"
                + "Área: " + area + " m²" + "\n"
                + "Valor sugerido: R$ " + String.format("%.2f", valorSugerido) + "\n"
                + "Data de construção: " + dataConstrucao + "\n"
                + "Data de anúncio: " + dataAnuncio + "\n"
                + "Quartos: " + qtdQuartos + "\n"
                + "Suítes: " + qtdSuites + "\n"
                + "Salas de estar: " + qtdSalaEstar + "\n"
                + "Salas de jantar: " + qtdSalasJantar + "\n"
                + "Vagas na garagem: " + qtdVagaGaragem + "\n"
                + "Armário embutido: " + armario + "\n"
                + "Descrição: " + descricao + "\n"
                + "Andar: " + andar + "º" + "\n"
                + "Valor do condomínio: R$ " + String.format("%.2f", valorCondominio) + "\n"
                + "Portaria 24h: " + portaria + "\n"
                + "Custo mensal estimado: R$ " + String.format("%.2f", calcularCustoMensal());
    }

    @Override
    public String toString() {
        return exibirDetalhes();
    }
}
