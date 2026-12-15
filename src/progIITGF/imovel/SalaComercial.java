package progIITGF.imovel;

import progIITGF.pessoa.Endereco;

import java.time.LocalDate;
import java.util.List;

public class SalaComercial extends Imovel {
    private int qtdBanheiro;
    private int qtdcomodo;

    public SalaComercial(CategoriaImovel categoria, int id, LocalDate dataConstrucao, Double area, Double valorSugerido, LocalDate dataAnuncio, CondicaoImovel status, List proprietariosIniciais, int qtdBanheiro, int qtdcomodo) {
        super(CategoriaImovel.SALACOMERCIAL, id, dataConstrucao, area, valorSugerido, dataAnuncio, status, proprietariosIniciais);
        this.qtdBanheiro = qtdBanheiro;
        this.qtdcomodo = qtdcomodo;
    }

    public int getQtdBanheiro() {
        return qtdBanheiro;
    }

    public int getQtdcomodo() {
        return qtdcomodo;
    }

    public void setQtdBanheiro(int qtdBanheiro) {
        this.qtdBanheiro = qtdBanheiro;
    }

    public void setQtdcomodo(int qtdcomodo) {
        this.qtdcomodo = qtdcomodo;
    }

    @Override
    public void atualizarStatus(CondicaoImovel s) {
        super.atualizarStatus(s);
    }

    @Override
    public Endereco getEndereco() {
        return this.endereco;
    }

    @Override
    public String exibirDetalhes() {
        return "===== Sala Comercial =====" + "\n"
                + "ID: " + id + "\n"
                + "Categoria: " + categoria + "\n"
                + "Finalidade: " + finalidade + "\n"
                + "Status: " + status + "\n"
                + "Área: " + area + " m²" + "\n"
                + "Valor sugerido: R$ " + valorSugerido + "\n"
                + "Data de construção: " + dataConstrucao + "\n"
                + "Data de anúncio: " + dataAnuncio + "\n"
                + "Quantidade de banheiros: " + qtdBanheiro + "\n"
                + "Quantidade de cômodos: " + qtdcomodo;
    }
    @Override
    public String toString() {
        return exibirDetalhes();
    }
}
