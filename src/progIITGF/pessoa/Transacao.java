package progIITGF.pessoa;

import progIITGF.imovel.Imovel;
import progIITGF.pessoa.Cliente;
import progIITGF.pessoa.FormaDePagamento;
import progIITGF.pessoa.Funcionario;

import java.time.LocalDate;

public class Transacao {
    private int numeroContrato;
    private TipoTransacao tipo;
    private Imovel imovel;
    private Cliente cliente;
    private Funcionario funcionario;
    private LocalDate data;
    private double valorReal;
    private double valorImobiliaria;
    private double comissaoFuncionario;
    private FormaDePagamento formaPagamento;

    public Transacao(int numeroContrato, TipoTransacao tipo, Imovel imovel,
                     Cliente cliente, Funcionario funcionario, LocalDate data,
                     double valorReal, double valorImobiliaria,
                     double comissaoFuncionario, FormaDePagamento formaPagamento) {
        this.numeroContrato = numeroContrato;
        this.tipo = tipo;
        this.imovel = imovel;
        this.cliente = cliente;
        this.funcionario = funcionario;
        this.data = data;
        this.valorReal = valorReal;
        this.valorImobiliaria = valorImobiliaria;
        this.comissaoFuncionario = comissaoFuncionario;
        this.formaPagamento = formaPagamento;
    }

    public int getNumeroContrato() {
        return numeroContrato;
    }

    public TipoTransacao getTipo() {
        return tipo;
    }

    public Imovel getImovel() {
        return imovel;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public Funcionario getFuncionario() {
        return funcionario;
    }

    public LocalDate getData() {
        return data;
    }

    public double getValorReal() {
        return valorReal;
    }

    public double getValorImobiliaria() {
        return valorImobiliaria;
    }

    public double getComissaoFuncionario() {
        return comissaoFuncionario;
    }

    public FormaDePagamento getFormaDePagamento() {
        return formaPagamento;
    }

    @Override
    public String toString() {
        return "Número do contrato: " + numeroContrato + "\n"
                + "Tipo: " + tipo + "\n"
                + "Cliente usuário: " + cliente.getNome() + "\n"
                + "Funcionário: " + funcionario.getNome() + "\n"
                + "Data: " + data + "\n"
                + "Valor real: R$ " + valorReal + "\n"
                + "Valor destinado à imobiliária: R$ " + valorImobiliaria + "\n"
                + "Comissão do funcionário: R$ " + comissaoFuncionario + "\n"
                + "Forma de pagamento: " + formaPagamento;
    }
}