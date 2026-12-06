package progIITGF.imovel;

public abstract class ImovelResidencial extends Imovel{
    protected int qtdQuartos;
    protected int qtdSuites;
    protected int qtdSalas;
    protected int qtdSalaEstar;
    protected int qtdVagaGaragem;
    protected Boolean possuiArmarioEmbutido;
    protected String descricao;

    public ImovelResidencial (int qtdQuartos, int qtdSuites, int qtdSalaEstar, int qtdSalas, int qtdVagaGaragem, Boolean possuiArmarioEmbutido, String descricao){
        this.qtdQuartos = qtdQuartos;
        this.qtdSalaEstar = qtdSalaEstar;
        this.possuiArmarioEmbutido = possuiArmarioEmbutido;
        this.qtdSalas = qtdSalas;
        this.qtdSuites = qtdSuites;
        this.qtdVagaGaragem = qtdVagaGaragem;
        this.descricao = descricao;
    }
}
