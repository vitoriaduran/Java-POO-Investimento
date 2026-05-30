package br.edu.cs.poo.ac.bolsa.negocio;

import br.edu.cs.poo.ac.bolsa.dao.DAOAtivo;
import br.edu.cs.poo.ac.bolsa.entidade.Ativo;
import br.edu.cs.poo.ac.bolsa.util.MensagensValidacao;

public class AtivoMediator{
    private static AtivoMediator instancia = new AtivoMediator();
    private DAOAtivo daoAtivo = new DAOAtivo();

    private AtivoMediator() {
    }

    public static AtivoMediator getInstancia() {
        return instancia;
    }
    
	private MensagensValidacao validar(Ativo ativo) {
	     MensagensValidacao msgs = new MensagensValidacao();
	    
	    if (ativo == null) {
	        msgs.adicionar("Ativo já existente.");
	  
	    }
	    if(ativo.getCodigo() <= 0) {
	    	msgs.adicionar("Código deve ser maior que zero.");
	    }
	    if (ativo.getDescricao() == null || ativo.getDescricao().trim().isEmpty()) {
	    	msgs.adicionar("Descrição é obrigatória.");
	    }
	    if (ativo.getValorMinimoAplicacao() < 0 || ativo.getValorMinimoAplicacao() > ativo.getValorMaximoAplicacao()) {
	    	msgs.adicionar("O valor minimo da aplicacao deve ser maior ou igual a zero e não pode ser maior que o valor máximo. ");
	    }
	    if (ativo.getValorMaximoAplicacao() < 0 || ativo.getValorMaximoAplicacao() < ativo.getValorMinimoAplicacao()) {
	    	msgs.adicionar("O valor maximo da aplicacao deve ser maior ou igual a zero e nao pode ser menor valor minimo da aplicacao ");
	    }
	    if (ativo.getTaxaMensalMinima() < 0 || ativo.getTaxaMensalMinima() > ativo.getTaxaMensalMaxima()) {
	    	msgs.adicionar("O valor da taxa mensal minima deve ser maior ou igual a zero e deve ser menor que taxa mensal maxima");
	    }
	    if (ativo.getTaxaMensalMaxima() < 0 || ativo.getTaxaMensalMaxima() < ativo.getTaxaMensalMinima() ) {
	    	msgs.adicionar("O valor da taxa mensal maxima deve ser maior ou igual a zero e deve ser maior que taxa mensal minima");
	    }
	    if (ativo.getFaixaMinimaPermitida() == null) {
	    	msgs.adicionar("Faixa minima permitida é obrigatoria");
	    }
	    if(ativo.getPrazoEmMeses() <= 0) {
	    	msgs.adicionar("O prazo em meses deve ser maior que zero");
	    }
	    return msgs;
	    
	}
	public MensagensValidacao incluir(Ativo ativo) {
		MensagensValidacao msgs = validar(ativo);
		if(msgs.estaVazio()) {
			boolean incluido = daoAtivo.incluir(ativo);
			if (!incluido) {
				msgs.adicionar("Ativo já existente.");
			}
			
		}
		return msgs;
	}
	
	public MensagensValidacao alterar(Ativo ativo) {
		MensagensValidacao msgs = validar(ativo);
		if(msgs.estaVazio()) {
			boolean alterado = daoAtivo.alterar(ativo);
			if(!alterado) {
				msgs.adicionar("Descrição é obrigatória.");
			}
		}
		return msgs;
	}
	public MensagensValidacao excluir(long codigo) {
		MensagensValidacao msgs = new MensagensValidacao(); 
		if(codigo <= 0) {
			msgs.adicionar("Código deve ser maior que zero.");
		}
		if(msgs.estaVazio()) {
			boolean excluido = daoAtivo.excluir(codigo);
			if(!excluido) {
				msgs.adicionar("Ativo não existente.");
			}
		}
		return msgs;
	}
	public Ativo buscar(long codigo) {
		if(codigo <= 0) {
			return null;
		}
		return daoAtivo.buscar(codigo);
	}

	

}
