package progIITGF;

import progIITGF.imovel.CategoriaImovel;
import progIITGF.imovel.CondicaoImovel;
import progIITGF.imovel.Imovel;
import progIITGF.imovel.ImovelApartamento;
import progIITGF.imovel.ImovelCasa;
import progIITGF.imovel.SalaComercial;
import progIITGF.imovel.Terreno;
import progIITGF.pessoa.Cliente;
import progIITGF.pessoa.ClienteProprietario;
import progIITGF.pessoa.ClienteUsuario;
import progIITGF.pessoa.Fiador;
import progIITGF.pessoa.FormaDePagamento;
import progIITGF.pessoa.Funcionario;
import progIITGF.pessoa.Imobiliaria;
import progIITGF.pessoa.Indicacao;
import progIITGF.pessoa.Pessoa;
import progIITGF.pessoa.TipoTransacao;
import progIITGF.pessoa.Transacao;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Imobiliaria<Object> imobiliaria = new Imobiliaria<>("Imobiliária Flamengo", "12.345.678/0001-99");
        carregarDadosIniciais(imobiliaria);

        int opcao = -1;
        do {
            System.out.println("\n===== " + imobiliaria.getNome() + " =====");
            System.out.println("1 - Listar todos os imóveis");
            System.out.println("2 - Listar imóveis disponíveis (Venda / Locação)");
            System.out.println("3 - Buscar imóveis por bairro");
            System.out.println("4 - Cadastrar imóvel");
            System.out.println("5 - Cadastrar pessoa (Proprietário / Usuário / Funcionário)");
            System.out.println("6 - Adicionar fiador ou indicação");
            System.out.println("7 - Listar pessoas cadastradas");
            System.out.println("8 - Registrar transação (Venda / Locação)");
            System.out.println("9 - Listar transações e folha salarial");
            System.out.println("10 - Testar login de funcionário");
            System.out.println("0 - Sair");
            System.out.print("Opção: ");

            try {
                opcao = Integer.parseInt(sc.nextLine().trim());
                switch (opcao) {
                    case 1:
                        listarImoveis(imobiliaria.getImoveis());
                        break;
                    case 2:
                        filtrarDisponiveis(imobiliaria, sc);
                        break;
                    case 3:
                        buscarPorBairro(imobiliaria, sc);
                        break;
                    case 4:
                        cadastrarImovel(imobiliaria, sc);
                        break;
                    case 5:
                        cadastrarPessoa(imobiliaria, sc);
                        break;
                    case 6:
                        adicionarFiadorOuIndicacao(imobiliaria, sc);
                        break;
                    case 7:
                        listarPessoas(imobiliaria);
                        break;
                    case 8:
                        registrarTransacao(imobiliaria, sc);
                        break;
                    case 9:
                        listarTransacoesESalarios(imobiliaria);
                        break;
                    case 10:
                        testarLogin(imobiliaria, sc);
                        break;
                    case 0:
                        System.out.println("Sistema encerrado.");
                        break;
                    default:
                        System.out.println("Opção inválida. Escolha um número de 0 a 10.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Erro: digite apenas números válidos.");
            } catch (IndexOutOfBoundsException e) {
                System.out.println("Erro: opção selecionada não existe na lista.");
            } catch (IllegalArgumentException | IllegalStateException e) {
                System.out.println("Erro: " + e.getMessage());
            } catch (NullPointerException e) {
                System.out.println("Erro: existe algum dado obrigatório vazio/nulo nesse registro.");
            } catch (Exception e) {
                System.out.println("Erro inesperado: " + e.getMessage());
            }
        } while (opcao != 0);

        sc.close();
    }

    private static void carregarDadosIniciais(Imobiliaria<Object> imobiliaria) {
        List<String> telProp1 = new ArrayList<>();
        telProp1.add("(34) 3210-1000");
        telProp1.add("(34) 99911-2233");

        ClienteProprietario prop1 = new ClienteProprietario(
                "george@email.com", "Masculino", "Casado", "Engenheiro",
                "111.222.333-44", "George Lucas", telProp1, new ArrayList<>()
        );

        List<String> telProp2 = new ArrayList<>();
        telProp2.add("(34) 99822-3344");

        ClienteProprietario prop2 = new ClienteProprietario(
                "Diogo@email.com", "Masculino", "Solteiro", "Arquiteto",
                "222.333.444-55", "Diogo Lemos", telProp2, new ArrayList<>()
        );

        imobiliaria.cadastrarCliente(prop1);
        imobiliaria.cadastrarCliente(prop2);

        List<String> telUser1 = new ArrayList<>();
        telUser1.add("(34) 99733-4455");

        ClienteUsuario user1 = new ClienteUsuario(
                "mateus@email.com", "Masculino", "Solteiro", "Analista",
                "333.444.555-66", "Mateus Lima", telUser1
        );

        List<String> telFiador = new ArrayList<>();
        telFiador.add("(34) 99100-2000");
        user1.adicionarFiador(new Fiador("999.888.777-66", "Pedro Lucas", telFiador));

        List<String> telInd1 = new ArrayList<>();
        telInd1.add("(34) 99200-3000");
        user1.adicionarIndicacao(new Indicacao("888.777.666-55", "Mateus Torquato", telInd1));

        List<String> telInd2 = new ArrayList<>();
        telInd2.add("(34) 99300-4000");
        user1.adicionarIndicacao(new Indicacao("777.666.555-44", "Pedro Henrique", telInd2));

        List<String> telUser2 = new ArrayList<>();
        telUser2.add("(34) 99644-5566");

        ClienteUsuario user2 = new ClienteUsuario(
                "fernanda@email.com", "Feminino", "Casada", "Médica",
                "444.555.666-77", "Fernanda Dias", telUser2
        );

        imobiliaria.cadastrarCliente(user1);
        imobiliaria.cadastrarCliente(user2);

        List<String> telFunc1 = new ArrayList<>();
        telFunc1.add("(34) 99555-6677");

        Funcionario func1 = new Funcionario(
                "555.666.777-88", "Juliana Ribeiro", telFunc1,
                "(34) 3214-5050", "(34) 3214-5051", "(34) 99555-6677",
                LocalDate.of(2022, 3, 15), "Corretora",
                3500.0, 3.0, "juliana", "123456"
        );

        List<String> telFunc2 = new ArrayList<>();
        telFunc2.add("(34) 99444-7788");

        Funcionario func2 = new Funcionario(
                "666.777.888-99", "Rafael Oliveira", telFunc2,
                "(34) 3215-6060", "(34) 3215-6061", "(34) 99444-7788",
                LocalDate.of(2024, 8, 1), "Corretor",
                2600.0, 2.5, "rafael", "123456"
        );

        imobiliaria.cadastrarFuncionario(func1);
        imobiliaria.cadastrarFuncionario(func2);

        List<ClienteProprietario> donosCasa = new ArrayList<>();
        donosCasa.add(prop1);
        donosCasa.add(prop2);

        ImovelCasa casa = new ImovelCasa(
                CategoriaImovel.CASA, 1, LocalDate.of(2018, 5, 20), 210.0,
                680000.0, LocalDate.of(2026, 9, 10), CondicaoImovel.DISPONIVEL,
                donosCasa, 3, 1, 1, 1, 2, true, "Casa com área gourmet e quintal amplo.", 210.0
        );
        casa.setFinalidade(TipoTransacao.VENDA);

        List<ClienteProprietario> donoApto = new ArrayList<>();
        donoApto.add(prop1);

        ImovelApartamento apto = new ImovelApartamento(
                CategoriaImovel.APARTAMENTO, 2, LocalDate.of(2021, 11, 5), 82.5,
                2400.0, LocalDate.of(2026, 10, 1), CondicaoImovel.DISPONIVEL,
                donoApto, 2, 1, 1, 1, 1, true, "Varanda gourmet.", 82.5,
                5, 480.0, true
        );
        apto.setCategoria(CategoriaImovel.APARTAMENTO);
        apto.setFinalidade(TipoTransacao.LOCACAO);

        List<ClienteProprietario> donoSala = new ArrayList<>();
        donoSala.add(prop2);

        SalaComercial sala = new SalaComercial(
                CategoriaImovel.SALACOMERCIAL, 3, LocalDate.of(2019, 4, 12), 55.0,
                1900.0, LocalDate.of(2026, 10, 15), CondicaoImovel.DISPONIVEL,
                donoSala, 2, 3
        );
        sala.setFinalidade(TipoTransacao.LOCACAO);

        List<ClienteProprietario> donoTerreno = new ArrayList<>();
        donoTerreno.add(prop2);

        Terreno terreno = new Terreno(
                CategoriaImovel.TERRENO, 4, LocalDate.of(2015, 1, 1), 360.0,
                290000.0, LocalDate.of(2026, 11, 2), CondicaoImovel.DISPONIVEL,
                donoTerreno, 12.0, false, 30.0
        );
        terreno.setFinalidade(TipoTransacao.VENDA);

        imobiliaria.cadastrarImovel(casa);
        imobiliaria.cadastrarImovel(apto);
        imobiliaria.cadastrarImovel(sala);
        imobiliaria.cadastrarImovel(terreno);
    }

    private static void listarImoveis(List<Imovel> lista) {
        if (lista == null || lista.isEmpty()) {
            System.out.println("Nenhum imóvel encontrado.");
            return;
        }
        for (Imovel imovel : lista) {
            System.out.println(imovel.exibirDetalhes());
            System.out.println("Finalidade: " + imovel.getFinalidade());
            System.out.println("----------------------------------------");
        }
    }

    private static void filtrarDisponiveis(Imobiliaria<Object> imobiliaria, Scanner sc) {
        int tipo = lerInteiro(sc, "Finalidade (1 - VENDA | 2 - LOCACAO): ");
        if (tipo == 1) {
            listarImoveis(imobiliaria.buscarDisponiveis(TipoTransacao.VENDA));
        } else if (tipo == 2) {
            listarImoveis(imobiliaria.buscarDisponiveis(TipoTransacao.LOCACAO));
        } else {
            System.out.println("Erro: opção de finalidade inválida. Digite 1 ou 2.");
        }
    }

    private static void buscarPorBairro(Imobiliaria<Object> imobiliaria, Scanner sc) {
        String bairro = lerTextoObrigatorio(sc, "Digite o bairro: ");
        try {
            listarImoveis(imobiliaria.buscarPorBairro(bairro));
        } catch (NullPointerException e) {
            System.out.println("Erro: existe imóvel sem endereço cadastrado (adicione setEndereco na classe Imovel).");
        }
    }

    private static void cadastrarImovel(Imobiliaria<Object> imobiliaria, Scanner sc) {
        List<ClienteProprietario> proprietarios = imobiliaria.getProprietarios();
        if (proprietarios.isEmpty()) {
            System.out.println("Erro: cadastre pelo menos um proprietário antes de cadastrar um imóvel.");
            return;
        }

        System.out.println("Categoria: 1-Casa | 2-Apartamento | 3-Sala Comercial | 4-Terreno");
        int cat = lerInteiro(sc, "Escolha: ");
        if (cat < 1 || cat > 4) {
            System.out.println("Erro: categoria inválida. Escolha de 1 a 4.");
            return;
        }

        int id = imobiliaria.gerarProximoIdImovel();
        double area = lerDoublePositivo(sc, "Área (m²): ");

        int ano = lerInteiro(sc, "Ano de construção: ");
        if (ano < 1800 || ano > LocalDate.now().getYear()) {
            System.out.println("Erro: ano de construção inválido.");
            return;
        }
        LocalDate dataConstrucao = LocalDate.of(ano, 1, 1);
        LocalDate dataAnuncio = LocalDate.now();

        double valor = lerDoublePositivo(sc, "Valor sugerido (R$): ");

        int fin = lerInteiro(sc, "Finalidade (1 - VENDA | 2 - LOCACAO): ");
        TipoTransacao finalidade;
        if (fin == 1) {
            finalidade = TipoTransacao.VENDA;
        } else if (fin == 2) {
            finalidade = TipoTransacao.LOCACAO;
        } else {
            System.out.println("Erro: finalidade inválida. Digite 1 ou 2.");
            return;
        }

        System.out.println("Escolha o proprietário:");
        for (int i = 0; i < proprietarios.size(); i++) {
            System.out.println((i + 1) + " - " + proprietarios.get(i).getNome());
        }
        int idxProp = lerIndice(sc, "Número: ", proprietarios.size());
        List<ClienteProprietario> donos = new ArrayList<>();
        donos.add(proprietarios.get(idxProp));

        Imovel novo = null;
        if (cat == 1 || cat == 2) {
            int quartos = lerInteiroNaoNegativo(sc, "Quartos: ");
            int suites = lerInteiroNaoNegativo(sc, "Suítes: ");
            int salasJantar = lerInteiroNaoNegativo(sc, "Salas de jantar: ");
            int salasEstar = lerInteiroNaoNegativo(sc, "Salas de estar: ");
            int vagas = lerInteiroNaoNegativo(sc, "Vagas na garagem: ");
            boolean armario = lerSimNao(sc, "Armário embutido (s/n): ");
            System.out.print("Descrição: ");
            String desc = sc.nextLine().trim();

            if (cat == 1) {
                novo = new ImovelCasa(CategoriaImovel.CASA, id, dataConstrucao, area, valor,
                        dataAnuncio, CondicaoImovel.DISPONIVEL, donos,
                        quartos, suites, salasJantar, salasEstar, vagas, armario, desc, area);
            } else {
                int andar = lerInteiroNaoNegativo(sc, "Andar: ");
                double condominio = lerDoubleNaoNegativo(sc, "Valor do condomínio (R$): ");
                boolean portaria = lerSimNao(sc, "Portaria 24h (s/n): ");
                novo = new ImovelApartamento(CategoriaImovel.APARTAMENTO, id, dataConstrucao, area, valor,
                        dataAnuncio, CondicaoImovel.DISPONIVEL, donos,
                        quartos, suites, salasJantar, salasEstar, vagas, armario, desc, area,
                        andar, condominio, portaria);
                novo.setCategoria(CategoriaImovel.APARTAMENTO);
            }
        } else if (cat == 3) {
            int banheiros = lerInteiroNaoNegativo(sc, "Quantidade de banheiros: ");
            int comodos = lerInteiroNaoNegativo(sc, "Quantidade de cômodos: ");
            if (comodos == 0) {
                System.out.println("Erro: a sala comercial deve ter pelo menos 1 cômodo.");
                return;
            }
            novo = new SalaComercial(CategoriaImovel.SALACOMERCIAL, id, dataConstrucao, area, valor,
                    dataAnuncio, CondicaoImovel.DISPONIVEL, donos, banheiros, comodos);
        } else {
            double largura = lerDoublePositivo(sc, "Largura (m): ");
            double comprimento = lerDoublePositivo(sc, "Comprimento (m): ");
            boolean aclive = lerSimNao(sc, "Possui aclive/declive (s/n): ");
            novo = new Terreno(CategoriaImovel.TERRENO, id, dataConstrucao, area, valor,
                    dataAnuncio, CondicaoImovel.DISPONIVEL, donos, largura, aclive, comprimento);
        }

        novo.setFinalidade(finalidade);
        imobiliaria.cadastrarImovel(novo);
        System.out.println("Imóvel #" + novo.getId() + " cadastrado com sucesso!");
    }

    private static void cadastrarPessoa(Imobiliaria<Object> imobiliaria, Scanner sc) {
        System.out.println("1 - Cliente Proprietário | 2 - Cliente Usuário | 3 - Funcionário");
        int tipo = lerInteiro(sc, "Tipo: ");
        if (tipo < 1 || tipo > 3) {
            System.out.println("Erro: tipo inválido. Escolha 1, 2 ou 3.");
            return;
        }

        String nome = lerTextoObrigatorio(sc, "Nome: ");
        String cpf = lerTextoObrigatorio(sc, "CPF: ");
        String tel = lerTextoObrigatorio(sc, "Telefone: ");
        List<String> telefones = new ArrayList<>();
        telefones.add(tel);

        if (tipo == 1 || tipo == 2) {
            String email = lerTextoObrigatorio(sc, "Email: ");
            String sexo = lerTextoObrigatorio(sc, "Sexo: ");
            String estadoCivil = lerTextoObrigatorio(sc, "Estado civil: ");
            String profissao = lerTextoObrigatorio(sc, "Profissão: ");

            if (tipo == 1) {
                imobiliaria.cadastrarCliente(new ClienteProprietario(
                        email, sexo, estadoCivil, profissao, cpf, nome, telefones, new ArrayList<>()));
                System.out.println("Cliente Proprietário cadastrado com sucesso!");
            } else {
                imobiliaria.cadastrarCliente(new ClienteUsuario(
                        email, sexo, estadoCivil, profissao, cpf, nome, telefones));
                System.out.println("Cliente Usuário cadastrado com sucesso!");
            }
        } else {
            System.out.print("Telefone residencial: ");
            String telRes = sc.nextLine().trim();
            System.out.print("Telefone de contato: ");
            String telCont = sc.nextLine().trim();
            String telCel = lerTextoObrigatorio(sc, "Telefone celular: ");
            String cargo = lerTextoObrigatorio(sc, "Cargo: ");
            double salario = lerDoubleNaoNegativo(sc, "Salário base (R$): ");
            double comissao = lerPercentual(sc, "Percentual de comissão (%): ");
            String usuario = lerTextoObrigatorio(sc, "Usuário de login: ");
            String senha = lerTextoObrigatorio(sc, "Senha: ");

            Funcionario f = new Funcionario(cpf, nome, telefones, telRes, telCont, telCel,
                    LocalDate.now(), cargo, salario, comissao, usuario, senha);
            imobiliaria.cadastrarFuncionario(f);
            System.out.println("Funcionário cadastrado com sucesso!");
        }
    }

    private static void adicionarFiadorOuIndicacao(Imobiliaria<Object> imobiliaria, Scanner sc) {
        List<ClienteUsuario> usuarios = imobiliaria.getClientesUsuarios();
        if (usuarios.isEmpty()) {
            System.out.println("Erro: nenhum cliente usuário cadastrado.");
            return;
        }

        for (int i = 0; i < usuarios.size(); i++) {
            ClienteUsuario u = usuarios.get(i);
            System.out.println((i + 1) + " - " + u.getNome()
                    + " (Fiadores: " + u.getFiadores().size()
                    + " | Indicações: " + u.getIndicacoes().size() + ")");
        }
        int idx = lerIndice(sc, "Escolha o cliente: ", usuarios.size());
        ClienteUsuario cliente = usuarios.get(idx);

        int op = lerInteiro(sc, "1 - Fiador | 2 - Indicação: ");
        if (op != 1 && op != 2) {
            System.out.println("Erro: opção inválida. Digite 1 ou 2.");
            return;
        }

        String nome = lerTextoObrigatorio(sc, "Nome: ");
        String cpf = lerTextoObrigatorio(sc, "CPF: ");
        String tel = lerTextoObrigatorio(sc, "Telefone: ");
        List<String> tels = new ArrayList<>();
        tels.add(tel);

        if (op == 1) {
            cliente.adicionarFiador(new Fiador(cpf, nome, tels));
            System.out.println("Fiador adicionado! Apto para locação: " + cliente.validarIndicacaoEFiador());
        } else {
            cliente.adicionarIndicacao(new Indicacao(cpf, nome, tels));
            System.out.println("Indicação adicionada! Apto para locação: " + cliente.validarIndicacaoEFiador());
        }
    }

    private static void listarPessoas(Imobiliaria<Object> imobiliaria) {
        List<Pessoa> pessoas = imobiliaria.getPessoas();
        if (pessoas.isEmpty()) {
            System.out.println("Nenhuma pessoa cadastrada.");
            return;
        }
        for (Pessoa p : pessoas) {
            System.out.println(p.dadosPessoa());
            if (p instanceof Cliente) {
                Cliente c = (Cliente) p;
                System.out.println("  " + c.dadosCliente());
            }
            if (p instanceof ClienteProprietario) {
                ClienteProprietario cp = (ClienteProprietario) p;
                System.out.println("  Tipo: Cliente Proprietário | Imóveis: " + cp.getImoveis().size());
            } else if (p instanceof ClienteUsuario) {
                ClienteUsuario cu = (ClienteUsuario) p;
                System.out.println("  Tipo: Cliente Usuário | Fiadores: " + cu.getFiadores().size()
                        + " | Indicações: " + cu.getIndicacoes().size()
                        + " | Apto locação: " + cu.validarIndicacaoEFiador());
            } else if (p instanceof Funcionario) {
                Funcionario f = (Funcionario) p;
                System.out.println("  Tipo: Funcionário | Cargo: " + f.getCargo()
                        + " | Salário Base: R$ " + String.format("%.2f", f.getSalarioBase())
                        + " | Comissão: " + f.getPercentualComissao() + "%"
                        + " | Login: " + f.getUsuario());
            }
            System.out.println("----------------------------------------");
        }
    }

    private static void registrarTransacao(Imobiliaria<Object> imobiliaria, Scanner sc) {
        if (imobiliaria.getImoveis().isEmpty()) {
            System.out.println("Erro: não há imóveis cadastrados.");
            return;
        }
        List<ClienteUsuario> usuarios = imobiliaria.getClientesUsuarios();
        if (usuarios.isEmpty()) {
            System.out.println("Erro: não há clientes usuários cadastrados.");
            return;
        }
        List<Funcionario> funcionarios = imobiliaria.getFuncionarios();
        if (funcionarios.isEmpty()) {
            System.out.println("Erro: não há funcionários cadastrados.");
            return;
        }

        listarImoveis(imobiliaria.getImoveis());
        int idImovel = lerInteiro(sc, "Digite o ID do imóvel: ");
        Imovel imovel = imobiliaria.buscarImovelPorId(idImovel);
        if (imovel == null) {
            System.out.println("Erro: imóvel #" + idImovel + " não encontrado.");
            return;
        }
        if (!imovel.estaDisponivel()) {
            System.out.println("Erro: esse imóvel não está disponível (Status atual: " + imovel.getStatus() + ").");
            return;
        }

        for (int i = 0; i < usuarios.size(); i++) {
            System.out.println((i + 1) + " - " + usuarios.get(i).getNome()
                    + " (Apto locação: " + usuarios.get(i).validarIndicacaoEFiador() + ")");
        }
        ClienteUsuario cliente = usuarios.get(lerIndice(sc, "Escolha o cliente usuário: ", usuarios.size()));

        for (int i = 0; i < funcionarios.size(); i++) {
            System.out.println((i + 1) + " - " + funcionarios.get(i).getNome()
                    + " (Comissão: " + funcionarios.get(i).getPercentualComissao() + "%)");
        }
        Funcionario funcionario = funcionarios.get(lerIndice(sc, "Escolha o funcionário: ", funcionarios.size()));

        int opTipo = lerInteiro(sc, "Tipo (1 - VENDA | 2 - LOCACAO): ");
        TipoTransacao tipo;
        if (opTipo == 1) {
            tipo = TipoTransacao.VENDA;
        } else if (opTipo == 2) {
            tipo = TipoTransacao.LOCACAO;
        } else {
            System.out.println("Erro: tipo de transação inválido. Digite 1 ou 2.");
            return;
        }

        if (imovel.getFinalidade() != tipo) {
            System.out.println("Erro: esse imóvel está disponível apenas para " + imovel.getFinalidade() + ".");
            return;
        }

        System.out.println("Pagamento: 1-DINHEIRO | 2-PIX | 3-CARTAO | 4-BOLETO | 5-FINANCIAMENTO");
        int opPag = lerInteiro(sc, "Escolha: ");
        FormaDePagamento pagamento;
        if (opPag == 1) {
            pagamento = FormaDePagamento.DINHEIRO;
        } else if (opPag == 2) {
            pagamento = FormaDePagamento.PIX;
        } else if (opPag == 3) {
            pagamento = FormaDePagamento.CARTAO;
        } else if (opPag == 4) {
            pagamento = FormaDePagamento.BOLETO;
        } else if (opPag == 5) {
            pagamento = FormaDePagamento.FINANCIAMENTO;
        } else {
            System.out.println("Erro: forma de pagamento inválida. Escolha de 1 a 5.");
            return;
        }

        double valorReal = lerDoublePositivo(sc, "Valor real negociado (R$): ");
        double percImobiliaria = lerPercentual(sc, "Percentual da imobiliária (%): ");

        Transacao t = new Transacao(false, cliente, 0, tipo, imovel, cliente, funcionario,
                LocalDate.now(), valorReal, 0, 0, pagamento);
        t.calcularValorImobiliaria(percImobiliaria);
        t.calcularComissao(funcionario.getPercentualComissao());

        imobiliaria.registrarTransacao(t);

        if (tipo == TipoTransacao.VENDA) {
            imovel.setStatus(CondicaoImovel.VENDIDO);
        } else {
            imovel.setStatus(CondicaoImovel.LOCADO);
        }

        System.out.println("Transação registrada com sucesso!");
        System.out.println(t);
    }

    private static void listarTransacoesESalarios(Imobiliaria<Object> imobiliaria) {
        System.out.println("--- TRANSAÇÕES ---");
        if (imobiliaria.getTransacoes().isEmpty()) {
            System.out.println("Nenhuma transação registrada.");
        } else {
            for (Transacao t : imobiliaria.getTransacoes()) {
                System.out.println(t);
                System.out.println("----------------------------------------");
            }
        }

        System.out.println("--- FOLHA SALARIAL ---");
        if (imobiliaria.getFuncionarios().isEmpty()) {
            System.out.println("Nenhum funcionário cadastrado.");
            return;
        }
        for (Funcionario f : imobiliaria.getFuncionarios()) {
            double totalComissoes = 0;
            for (Transacao t : imobiliaria.getTransacoes()) {
                if (t.getFuncionario() == f) {
                    totalComissoes += t.getComissaoFuncionario();
                }
            }
            double salarioTotal = f.getSalarioBase() + totalComissoes;
            System.out.println(f.getNome() + " | Base: R$ " + String.format("%.2f", f.getSalarioBase())
                    + " | Comissões: R$ " + String.format("%.2f", totalComissoes)
                    + " | Total: R$ " + String.format("%.2f", salarioTotal));
        }
    }

    private static void testarLogin(Imobiliaria<Object> imobiliaria, Scanner sc) {
        String usuario = lerTextoObrigatorio(sc, "Usuário: ");
        String senha = lerTextoObrigatorio(sc, "Senha: ");

        Funcionario f = imobiliaria.autenticarFuncionario(usuario, senha);
        if (f != null) {
            System.out.println("Login aprovado! Bem-vindo(a), " + f.getNome());
            System.out.println("Hash armazenado: " + f.getSenhaHash());
        } else {
            System.out.println("Usuário ou senha incorretos.");
        }
    }

    private static int lerInteiro(Scanner sc, String mensagem) {
        while (true) {
            try {
                System.out.print(mensagem);
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Valor inválido! Digite um número inteiro.");
            }
        }
    }

    private static int lerInteiroNaoNegativo(Scanner sc, String mensagem) {
        while (true) {
            int valor = lerInteiro(sc, mensagem);
            if (valor >= 0) {
                return valor;
            }
            System.out.println("O valor não pode ser negativo.");
        }
    }

    private static int lerIndice(Scanner sc, String mensagem, int tamanhoLista) {
        while (true) {
            int escolha = lerInteiro(sc, mensagem);
            if (escolha >= 1 && escolha <= tamanhoLista) {
                return escolha - 1;
            }
            System.out.println("Opção inválida! Escolha um número entre 1 e " + tamanhoLista + ".");
        }
    }

    private static double lerDouble(Scanner sc, String mensagem) {
        while (true) {
            try {
                System.out.print(mensagem);
                return Double.parseDouble(sc.nextLine().trim().replace(",", "."));
            } catch (NumberFormatException e) {
                System.out.println("Valor inválido! Digite um número (ex.: 1500.50).");
            }
        }
    }

    private static double lerDoublePositivo(Scanner sc, String mensagem) {
        while (true) {
            double valor = lerDouble(sc, mensagem);
            if (valor > 0) {
                return valor;
            }
            System.out.println("O valor deve ser maior que zero.");
        }
    }

    private static double lerDoubleNaoNegativo(Scanner sc, String mensagem) {
        while (true) {
            double valor = lerDouble(sc, mensagem);
            if (valor >= 0) {
                return valor;
            }
            System.out.println("O valor não pode ser negativo.");
        }
    }

    private static double lerPercentual(Scanner sc, String mensagem) {
        while (true) {
            double valor = lerDouble(sc, mensagem);
            if (valor >= 0 && valor <= 100) {
                return valor;
            }
            System.out.println("Digite um percentual entre 0 e 100.");
        }
    }

    private static String lerTextoObrigatorio(Scanner sc, String mensagem) {
        while (true) {
            System.out.print(mensagem);
            String texto = sc.nextLine().trim();
            if (!texto.isEmpty()) {
                return texto;
            }
            System.out.println("Esse campo não pode ficar vazio.");
        }
    }

    private static boolean lerSimNao(Scanner sc, String mensagem) {
        while (true) {
            System.out.print(mensagem);
            String resp = sc.nextLine().trim();
            if (resp.equalsIgnoreCase("s") || resp.equalsIgnoreCase("sim")) {
                return true;
            }
            if (resp.equalsIgnoreCase("n") || resp.equalsIgnoreCase("nao") || resp.equalsIgnoreCase("não")) {
                return false;
            }
            System.out.println("Digite apenas 's' para sim ou 'n' para não.");
        }
    }
}