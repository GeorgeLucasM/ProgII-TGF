package progIITGF.imovel;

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
    public Boolean estaDisponivel() {
        return true;
    }

    @Override
    public void atualizarStatus(CondicaoImovel s) {
        super.atualizarStatus(s);
    }

    @Override
    public void getEndereco() {

    }

    @Override
    public String exibirDetalhes() {
        return "SalaComercial{" +
                "qtdBanheiro=" + qtdBanheiro +
                ", qtdcomodo=" + qtdcomodo +
                ", categoria=" + categoria +
                ", id=" + id +
                ", dataConstrucao=" + dataConstrucao +
                ", valorSugerido=" + valorSugerido +
                ", area=" + area +
                ", dataAnuncio=" + dataAnuncio +
                ", status=" + status +
                '}';
    }
}
