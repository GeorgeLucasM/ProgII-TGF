package progIITGF.imovel;

import progIITGF.pessoa.Endereco;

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
    public Endereco getEndereco() {
        return this.endereco;
    }

    @Override
    public String exibirDetalhes() {
        String aclive = "Não";
        if (possuiAcliveDeclive) {
            aclive = "Sim";
        }
        return "===== Terreno =====" + "\n"
                + "ID: " + id + "\n"
                + "Categoria: " + categoria + "\n"
                + "Finalidade: " + finalidade + "\n"
                + "Status: " + status + "\n"
                + "Área: " + area + " m²" + "\n"
                + "Valor sugerido: R$ " + String.format("%.2f", valorSugerido) + "\n"
                + "Data de construção: " + dataConstrucao + "\n"
                + "Data de anúncio: " + dataAnuncio + "\n"
                + "Largura: " + largura + " m" + "\n"
                + "Comprimento: " + comprimento + " m" + "\n"
                + "Possui aclive/declive: " + aclive;
    }

    @Override
    public String toString() {
        return exibirDetalhes();
    }
}
