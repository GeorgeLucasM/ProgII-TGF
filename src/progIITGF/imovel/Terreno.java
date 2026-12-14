package progIITGF.imovel;

import java.time.LocalDate;
import java.util.List;

public class Terreno extends Imovel {
    private Double largura;
    private Double comprimento;
    private Boolean possuiAclive = true;
    private Boolean possuiDeclive = true;

    public Terreno(CategoriaImovel categoria, int id, LocalDate dataConstrucao, Double area, Double valorSugerido, LocalDate dataAnuncio, CondicaoImovel status, List proprietariosIniciais, Double largura, Boolean possuiAclive, Double comprimento, Boolean possuiDeclive) {
        super(CategoriaImovel.TERRENO, id, dataConstrucao, area, valorSugerido, dataAnuncio, status, proprietariosIniciais);
        this.largura = largura;
        this.possuiAclive = possuiAclive;
        this.comprimento = comprimento;
        this.possuiDeclive = possuiDeclive;
    }

    public Double getLargura() {
        return largura;
    }

    public Double getComprimento() {
        return comprimento;
    }

    public Boolean getPossuiAclive() {
        return possuiAclive;
    }

    public Boolean getPossuiDeclive() {
        return possuiDeclive;
    }

    public void setPossuiDeclive(Boolean possuiDeclive) {
        this.possuiDeclive = possuiDeclive;
    }

    public void setLargura(Double largura) {
        this.largura = largura;
    }

    public void setComprimento(Double comprimento) {
        this.comprimento = comprimento;
    }

    public void setPossuiAclive(Boolean possuiAclive) {
        this.possuiAclive = possuiAclive;
    }

    @Override
    public Boolean estaDisponivel() {
        return true;
    }

    @Override
    public void getEndereco() {

    }

    @Override
    public String exibirDetalhes() {
        return "Terreno{" +
                "largura=" + largura +
                ", comprimento=" + comprimento +
                ", possuiAclive=" + possuiAclive +
                ", possuiDeclive=" + possuiDeclive +
                ", categoria=" + categoria +
                ", id=" + id +
                ", dataConstrucao=" + dataConstrucao +
                ", area=" + area +
                ", valorSugerido=" + valorSugerido +
                ", status=" + status +
                ", dataAnuncio=" + dataAnuncio +
                '}';
    }
}
