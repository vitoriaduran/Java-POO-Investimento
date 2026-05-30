package br.edu.cs.poo.ac.bolsa.negocio;

import br.edu.cs.poo.ac.bolsa.entidade.Endereco;
import br.edu.cs.poo.ac.bolsa.entidade.InvestidorEmpresa;
import br.edu.cs.poo.ac.bolsa.entidade.InvestidorPessoa;
import br.edu.cs.poo.ac.bolsa.entidade.Contatos;
import br.edu.cs.poo.ac.bolsa.entidade.FaixaRenda;

import br.edu.cs.poo.ac.bolsa.dao.DAOInvestidorPessoa;
import br.edu.cs.poo.ac.bolsa.dao.DAOInvestidorEmpresa;

import br.edu.cs.poo.ac.bolsa.util.MensagensValidacao;


public class InvestidorMediator {

    private DAOInvestidorPessoa daoInvestidorAtivo = new DAOInvestidorPessoa();
    private DAOInvestidorEmpresa daoInvestidorEmpresa = new DAOInvestidorEmpresa();

    private MensagensValidacao validarEndereco(Endereco endereco) {
        MensagensValidacao msgs = new MensagensValidacao();

        if (endereco == null) {
            msgs.adicionar("Endereço obrigatório.");
            return msgs;
        }

        if (endereco.getLogradouro() == null || endereco.getLogradouro().isEmpty()) {
            msgs.adicionar("Logradouro é obrigatório.");
        }
        if (endereco.getNumero() == null || endereco.getNumero().isEmpty()) {
            msgs.adicionar("Número é obrigatório.");
        }
        if (endereco.getPais() == null || endereco.getPais().isEmpty()) {
            msgs.adicionar("País é obrigatório.");
        }
        if (endereco.getCep() == null || endereco.getCep().isEmpty()) {
            msgs.adicionar("CEP é obrigatório.");
        }
        if (endereco.getEstado() == null || endereco.getEstado().isEmpty()) {
            msgs.adicionar("Estado é obrigatório.");
        }
        if (endereco.getCidade() == null || endereco.getCidade().isEmpty()) {
            msgs.adicionar("Cidade é obrigatório.");
        }

        return msgs;
    }

    private MensagensValidacao validarContatos(Contatos contatos, boolean ehPessoaJuridica) {
        MensagensValidacao msgs = new MensagensValidacao();

        if (contatos == null) {
            msgs.adicionar("Contato é obrigatório.");
            return msgs;
        }

        String email = contatos.getEmail();
        if (email == null || email.isEmpty()) {
            msgs.adicionar("E-mail é obrigatório.");
        } else if (!email.contains("@") || !email.contains(".")) {
            msgs.adicionar("E-mail inválido.");
        }

        String fixo = contatos.getTelefoneFixo();
        String celular = contatos.getTelefoneCelular();
        String whats = contatos.getNumeroWhatsApp();

        if ((fixo == null || fixo.isEmpty()) &&
            (celular == null || celular.isEmpty()) &&
            (whats == null || whats.isEmpty())) {
            msgs.adicionar("Pelo menos um telefone deve ser informado.");
        }

        if (fixo != null && !fixo.isEmpty() && !fixo.matches("\\d+")) {
            msgs.adicionar("Telefone fixo deve conter apenas números.");
        }

        if (whats != null && !whats.isEmpty() && !whats.matches("\\d+")) {
            msgs.adicionar("WhatsApp deve conter apenas números.");
        }

        if (celular != null && !celular.isEmpty() && !celular.matches("\\d+")) {
            msgs.adicionar("Telefone celular deve conter apenas números.");
        }

        if (ehPessoaJuridica) {
            if (contatos.getNomeParaContato() == null ||contatos.getNomeParaContato().isEmpty()) {
                msgs.adicionar("Nome para contato é obrigatório para pessoa jurídica.");
            }
        }

        return msgs;
    }

    private MensagensValidacao validar(DadosInvestidor dadosInv) {
        MensagensValidacao msgs = new MensagensValidacao();

        if (dadosInv.getBonus() != null &&
        	    dadosInv.getBonus().compareTo(java.math.BigDecimal.ZERO) < 0) {
        	    msgs.adicionar("O bônus deve ser maior ou igual a zero.");
        	}
       
        if (dadosInv.getNome() == null || dadosInv.getNome().trim().isEmpty()) {
            msgs.adicionar("O nome é obrigatório.");
        }

        if (dadosInv.getDataCriacao() == null) {
            msgs.adicionar("A data de criação é obrigatória.");
        } else if (dadosInv.getDataCriacao().isAfter(java.time.LocalDate.now())) {
            msgs.adicionar("A data de criação não pode ser maior que a data atual.");
        }

        if (dadosInv.getBonus() == null) {
            msgs.adicionar("O bônus é obrigatório.");
        } else if (dadosInv.getBonus().compareTo(java.math.BigDecimal.ZERO) < 0) {
            msgs.adicionar("O bônus deve ser maior ou igual a zero.");
        }

        if (dadosInv.getEndereco() == null) {
            msgs.adicionar("O endereço é obrigatório.");
        } else {
            msgs.adicionar(validarEndereco(dadosInv.getEndereco()));
        }

        if (dadosInv.getContatos() == null) {
            msgs.adicionar("Os contatos são obrigatórios.");
        } else {
            msgs.adicionar(validarContatos(
                    dadosInv.getContatos(),
                    dadosInv.ehInvestidorEmpresa()
            ));
        }

        return msgs;
    }

    private MensagensValidacao validarInvestidorEmpresa(InvestidorEmpresa ie) {
        MensagensValidacao msgs = new MensagensValidacao();

        if (ie == null) {
            msgs.adicionar("Investidor Empresa não pode ser nulo.");
            return msgs;
        }

        DadosInvestidor dadosInv = new DadosInvestidor(ie, null);
        msgs.adicionar(validar(dadosInv));

        if (ie.getCnpj() == null || ie.getCnpj().trim().isEmpty()|| ie.getCnpj().length()!=14) {
            msgs.adicionar("CNPJ é obrigatório.");
        } 

        if (ie.getFaturamento() < 100000.0) {
            msgs.adicionar("O faturamento deve ser maior ou igual a 100.000,00.");
        }

        return msgs;
    }

    private MensagensValidacao validarInvestidorPessoa(InvestidorPessoa ip) {
        MensagensValidacao msgs = new MensagensValidacao();

        if (ip == null) {
            msgs.adicionar("Investidor Pessoa não pode ser nulo.");
            return msgs;
        }

        DadosInvestidor dadosInv = new DadosInvestidor(null, ip);
        msgs.adicionar(validar(dadosInv));

        if (ip.getCpf() == null || ip.getCpf().trim().isEmpty() || ip.getCpf().length() !=11) {
            msgs.adicionar("CPF é obrigatório.");
        } 

        if (ip.getRenda() < 10000.0) {
            msgs.adicionar("A renda deve ser maior ou igual a 10.000,00.");
        }

        if (ip.getRenda() >= 10000.0 && ip.getRenda() < 20000.0) {
            ip.setFaixaRenda(FaixaRenda.DIFERENCIADA);
        } else if (ip.getRenda() >= 20000.0) {
            ip.setFaixaRenda(FaixaRenda.PREMIUM);
        }

        return msgs;
    }

    public MensagensValidacao incluirInvestidorEmpresa(InvestidorEmpresa ie) {
        MensagensValidacao msgs = validarInvestidorEmpresa(ie);

        if (msgs.estaVazio()) {
            boolean incluido = daoInvestidorEmpresa.incluir(ie);
            if (!incluido) {
                msgs.adicionar("Investidor Empresa já existente.");
            }
        }

        return msgs;
    }

    public MensagensValidacao alterarInvestidorEmpresa(InvestidorEmpresa ie) {
    	  MensagensValidacao msgs = new MensagensValidacao();

    	    if (ie == null) {
    	        msgs.adicionar("Investidor Empresa não existente.");
    	        return msgs;
    	    }

    	    boolean alterado = daoInvestidorEmpresa.alterar(ie);
    	    if (!alterado) {
    	        msgs.adicionar("Investidor Empresa não existente.");
    	    }

    	    return msgs;
    }

    public MensagensValidacao excluirInvestidorEmpresa(String cnpj) {
        MensagensValidacao msgs = new MensagensValidacao();

         if (cnpj == null|| cnpj.trim().isEmpty() || cnpj.length()!=14) {
        	 msgs.adicionar("CNPJ é obrigatório.");
             return msgs;
         }
         boolean excluiu = daoInvestidorEmpresa.excluir(cnpj);
         if (!excluiu) {
              msgs.adicionar("Investidor Empresa não existente.");
         }
 
        return msgs;
    }

    public InvestidorEmpresa buscarInvestidorEmpresa(String cnpj) {
        if (cnpj == null || cnpj.trim().isEmpty() || cnpj.length() != 14) {
            return null;
        }
        return daoInvestidorEmpresa.buscar(cnpj);
    }

    public MensagensValidacao incluirInvestidorPessoa(InvestidorPessoa ip) {
        MensagensValidacao msgs = validarInvestidorPessoa(ip);

        if (msgs.estaVazio()) {
            boolean incluido = daoInvestidorAtivo.incluir(ip);
            if (!incluido) {
                msgs.adicionar("Investidor Pessoa já existente.");
            }
        }

        return msgs;
    }

    public MensagensValidacao alterarInvestidorPessoa(InvestidorPessoa ip) {
    	MensagensValidacao msgs = new MensagensValidacao();
        if (ip == null) {
            msgs.adicionar("Investidor Pessoa não pode ser nulo.");
            return msgs;
        }

        if (ip.getCpf() == null || ip.getCpf().trim().isEmpty() || ip.getCpf().length() != 11) {
            msgs.adicionar("CPF inválido.");
        }

        if (ip.getNome() == null || ip.getNome().trim().isEmpty()) {
            msgs.adicionar("O nome é obrigatório.");
        }

        if (msgs.estaVazio()) {
            boolean alterado = daoInvestidorAtivo.alterar(ip);
            if (!alterado) {
                msgs.adicionar("Investidor Pessoa não existente.");
            }
        }

        return msgs;

    }

    public MensagensValidacao excluirInvestidorPessoa(String cpf) {
        MensagensValidacao msgs = new MensagensValidacao();
        if (cpf == null || cpf.trim().isEmpty() || cpf.length() != 11) {
            msgs.adicionar("CPF é obrigatório.");
            return msgs;
        }
        boolean excluido = daoInvestidorAtivo.excluir(cpf);
        if (!excluido) {
              msgs.adicionar("Investidor Pessoa não existente.");
         }
        return msgs;
    }

    public InvestidorPessoa buscarInvestidorPessoa(String cpf) {
        if (cpf == null || cpf.trim().isEmpty() || cpf.length()!=11) {
            return null;
        }

        return (InvestidorPessoa) daoInvestidorAtivo.buscar(cpf);
    }
}