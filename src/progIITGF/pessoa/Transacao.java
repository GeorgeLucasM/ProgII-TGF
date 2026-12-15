package progIITGF.pessoa;

import progIITGF.imovel.CondicaoImovel;
import progIITGF.imovel.Imovel;
import progIITGF.pessoa.ClienteUsuario;
import progIITGF.pessoa.Cliente;
import progIITGF.pessoa.FormaDePagamento;
import progIITGF.pessoa.Funcionario;

import java.time.LocalDate;

public class Transacao {
    private static int contadorContrato = 0;
    private Boolean finalizada;
    private ClienteUsuario clienteUsuario;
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

    public Transacao(Boolean finalizada, ClienteUsuario clienteUsuario, int numeroContrato, TipoTransacao tipo, Imovel imovel, Cliente cliente, Funcionario funcionario, LocalDate data, double valorReal, double valorImobiliaria, double comissaoFuncionario, FormaDePagamento formaPagamento) {
        this.finalizada = finalizada;
        this.clienteUsuario = clienteUsuario;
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
        try {
            if (imovel == null || clienteUsuario == null || funcionario == null) {
                throw new IllegalArgumentException();
            }
        }catch (IllegalArgumentException e){
            IO.println("Imovel, cliente e usuarios sem valor" +e);
        }
        try {
            if (valorReal <= 0) {
              throw new IllegalArgumentException();
            }
        } catch (IllegalArgumentException e) {
            IO.println("O valor nao pode ser menor que 0" + e);
        }
    }
    public double calcularValorImobiliaria(double p) {
        this.valorImobiliaria = this.valorReal * (p / 100.0);
        return this.valorImobiliaria;
    }

    public double calcularComissao(double p) {
        this.comissaoFuncionario = this.valorReal * (p / 100.0);
        return this.comissaoFuncionario;
    }
    public void finalizarTransacao() {
        if (finalizada) {
            throw new IllegalStateException("Essa transação já foi finalizada.");
        }else if (!imovel.estaDisponivel()) {
            throw new IllegalStateException("O imóvel não está disponível.");
        }else if (tipo == TipoTransacao.LOCACAO && !clienteUsuario.validarIndicacaoEFiador()){
            throw new IllegalStateException("Para locação, o cliente precisa de pelo menos 1 fiador e 2 indicações.");
        }else{
            if (tipo == TipoTransacao.VENDA) {
                imovel.atualizarStatus(CondicaoImovel.VENDIDO);
            } else {
                imovel.atualizarStatus(CondicaoImovel.LOCADO);
            }
        }

        contadorContrato++;
        this.numeroContrato= contadorContrato;
        this.finalizada = true;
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

    public boolean isFinalizada() {
        return finalizada;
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