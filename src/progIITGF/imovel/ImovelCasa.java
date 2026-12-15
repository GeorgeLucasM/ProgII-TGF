package progIITGF.imovel;

import progIITGF.pessoa.Endereco;

import java.time.LocalDate;
import java.util.List;

public class ImovelCasa extends Imovel{
    protected int qtdQuartos;
    protected int qtdSuites;
    protected int qtdSalasJantar;
    protected int qtdSalaEstar;
    protected int qtdVagaGaragem;
    protected Boolean possuiArmarioEmbutido;
    protected String descricao;
    protected Double area;

    public ImovelCasa(CategoriaImovel categoria, int id, LocalDate dataConstrucao, Double area, Double valorSugerido, LocalDate dataAnuncio, CondicaoImovel status, List proprietariosIniciais, int qtdQuartos, int qtdSuites, int qtdSalasJantar, int qtdSalaEstar, int qtdVagaGaragem, Boolean possuiArmarioEmbutido, String descricao, Double area1) {
        super(CategoriaImovel.CASA, id, dataConstrucao, area, valorSugerido, dataAnuncio, status, proprietariosIniciais);
        this.qtdQuartos = qtdQuartos;
        this.qtdSuites = qtdSuites;
        this.qtdSalasJantar = qtdSalasJantar;
        this.qtdSalaEstar = qtdSalaEstar;
        this.qtdVagaGaragem = qtdVagaGaragem;
        this.possuiArmarioEmbutido = possuiArmarioEmbutido;
        this.descricao = descricao;
        this.area = area1;
    }


    public int getQtdQuartos() {
        return qtdQuartos;
    }

    public int getQtdSuites() {
        return qtdSuites;
    }

    public int getQtdSalasJantar() {
        return qtdSalasJantar;
    }

    public int getQtdSalaEstar() {
        return qtdSalaEstar;
    }

    public int getQtdVagaGaragem() {
        return qtdVagaGaragem;
    }

    public Boolean getPossuiArmarioEmbutido() {
        return possuiArmarioEmbutido;
    }

    public String getDescricao() {
        return descricao;
    }

    @Override
    public Endereco getEndereco() {
        return this.endereco;
    }

    @Override
    public void atualizarStatus(CondicaoImovel s) {
        super.atualizarStatus(s);
    }

    @Override
    public String exibirDetalhes() {
        String armario = "Não";
        if (Boolean.TRUE.equals(possuiArmarioEmbutido)) {
            armario = "Sim";
        }
        return "===== Casa =====" + "\n"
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
                + "Descrição: " + descricao;
    }

    @Override
    public String toString() {
        return exibirDetalhes();
    }
}
