package progIITGF.imovel;

import java.time.LocalDate;
import java.util.List;

public class Terreno extends Imovel {
    private Double largura;
    private Double comprimento;
    private boolean possuiAcliveDeclive;

    public Terreno(CategoriaImovel categoria, int id, LocalDate dataConstrucao, Double area, Double valorSugerido, LocalDate dataAnuncio, CondicaoImovel status, List proprietariosIniciais, Double largura, Boolean possuiAcliveDeclive, Double comprimento) {
        super(CategoriaImovel.TERRENO, id, dataConstrucao, area, valorSugerido, dataAnuncio, status, proprietariosIniciais);
        this.largura = largura;
        this.possuiAcliveDeclive = possuiAcliveDeclive;
        this.comprimento = comprimento;
    }

    public Double getLargura() {
        return largura;
    }

    public Double getComprimento() {
        return comprimento;
    }

    public void setLargura(Double largura) {
        this.largura = largura;
    }

    public void setComprimento(Double comprimento) {
        this.comprimento = comprimento;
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
        String aclive = possuiAcliveDeclive ? "Sim" : "Não";
        return "dimensões do terreno: " +
                "largura " + largura +
                ", comprimento " + comprimento +
                ", possuiAclive " + aclive +
                ", categoria " + categoria +
                ", id " + id +
                ", dataConstrucao " + dataConstrucao +
                ", area " + area +
                ", valorSugerido " + valorSugerido +
                ", status " + status +
                ", dataAnuncio " + dataAnuncio;
    }
}
