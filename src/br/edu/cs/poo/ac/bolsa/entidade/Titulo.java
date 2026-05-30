package br.edu.cs.poo.ac.bolsa.entidade;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.math.MathContext;
import java.time.format.DateTimeFormatter;

public class Titulo implements Serializable{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private InvestidorPessoa investidorPessoa; 
	private InvestidorEmpresa investidorEmpresa; 
	private Ativo ativo; 
	private BigDecimal valorInvestido; 
	private BigDecimal valorAtual; 
	private BigDecimal taxaDiaria; 
	private LocalDate dataAplicacao; 
	private LocalDate dataVencimento; 
	private LocalDate dataUltimoRendimento; 
	private StatusTitulo status; 
    
	public Titulo() {
		
	}
	public Titulo(InvestidorPessoa investidorPessoa, InvestidorEmpresa investidorEmpresa, Ativo ativo,
			BigDecimal valorInvestido,BigDecimal valorAtual,BigDecimal taxaDiaria,
			LocalDate dataAplicacao,LocalDate dataVencimento,LocalDate dataUltimoRendimento, StatusTitulo status) {
	        
		    this.investidorPessoa = investidorPessoa;
		    this.investidorEmpresa = investidorEmpresa;
		    this.ativo = ativo;
		    this.valorInvestido = valorInvestido;
		    this.valorAtual = valorAtual;
		    this.taxaDiaria = taxaDiaria;
		    this.dataAplicacao = dataAplicacao;
		    this.dataVencimento = dataVencimento;
		    this.dataUltimoRendimento = dataUltimoRendimento;
		    this.status = status;
	}
	
	public InvestidorPessoa getInvestidorPessoa() {
		return investidorPessoa;
	}
	public void setInvestidorPessoa(InvestidorPessoa investidorPessoa) {
		this.investidorPessoa = investidorPessoa;
	}
	
	public InvestidorEmpresa getInvestidorEmpresa() {
		return investidorEmpresa;
	}
	public void setInvestidorEmpresa(InvestidorEmpresa investidorEmpresa) {
		this.investidorEmpresa = investidorEmpresa;
	}
	
	public Ativo getAtivo() {
		return ativo;
	}
	public void setAtivo(Ativo ativo) {
		this.ativo = ativo;
	}
	
	public BigDecimal getValorInvestido() {
		return valorInvestido;
	}
	public void setValorInvestido(BigDecimal valorInvestido) {
		this.valorInvestido = valorInvestido;
	}
	
	public BigDecimal getValorAtual() {
		return valorAtual;
	}
	public void setValorAtual(BigDecimal valorAtual) {
		this.valorAtual = valorAtual;
	}
	
	public BigDecimal getTaxaDiaria() {
		return taxaDiaria;
	}
	public void setTaxaDiaria(BigDecimal taxaDiaria) {
		this.taxaDiaria = taxaDiaria;
	}
	
	public LocalDate getDataAplicacao() {
		return dataAplicacao;
	}
	public void setDataAplicacao(LocalDate dataAplicacao) {
		this.dataAplicacao = dataAplicacao;
	}
	
	public LocalDate getDataVencimento() {
		return dataVencimento;
	}
	public void setDataVencimento(LocalDate dataVencimento) {
		this.dataVencimento = dataVencimento;
	}
	
	public LocalDate getDataUltimoRendimento() {
		return dataUltimoRendimento;
	}
	public void setDataUltimoRendimento(LocalDate dataUltimoRendimento) {
		this.dataUltimoRendimento = dataUltimoRendimento;
	}
	
	public StatusTitulo getStatus() {
		return status;
	}
	public void setStatus(StatusTitulo status) {
		this.status = status;
	}
	
	public boolean render() {
		LocalDate hoje = LocalDate.now();	
		
		if (this.dataUltimoRendimento != null && !hoje.isAfter(this.dataUltimoRendimento)) {
            return false;
        }
		
		if(this.status != StatusTitulo.ATIVO) {
			return false;
		}
		if (!hoje.isBefore(this.dataVencimento)) {
			return false;
		}
		
		if(!hoje.isAfter(this.dataAplicacao)){
			return false;
		}
		
		if (this.dataUltimoRendimento != null && !hoje.isAfter(this.dataUltimoRendimento)) {
	        return false;
	    }
		
		long DD;
		
		if(this.dataUltimoRendimento == null) {
			DD = java.time.temporal.ChronoUnit.DAYS.between(this.dataAplicacao, hoje);
		}
		else {
			DD = java.time.temporal.ChronoUnit.DAYS.between(this.dataUltimoRendimento, hoje);
		}
		if (DD <=0) {
			return false;
		}
		BigDecimal taxaDivida = this.taxaDiaria.divide(new BigDecimal("100"), MathContext.DECIMAL128);
		BigDecimal base  = BigDecimal.ONE.add(taxaDivida);
		
		int diasInt = (int)DD;
		
		BigDecimal fatorPontencial = base.pow(diasInt,  MathContext.DECIMAL128);
	   	this.valorAtual = this.valorAtual.multiply(fatorPontencial,  MathContext.DECIMAL128);
        
	   	this.dataUltimoRendimento = hoje;
        return true;
	}
   	public String getNumero() {
   		DateTimeFormatter formatoData = DateTimeFormatter.ofPattern("yyyyMMdd0000");
   		String dataFormatada = this.dataAplicacao.format(formatoData);
   		
   		String codigoAtivo = String.valueOf(this.ativo.getCodigo());
   		
   		if (this.investidorPessoa!= null) {
   			return "000" + this.investidorPessoa.getCpf() + codigoAtivo + dataFormatada;
   		}
   		else if(this.investidorEmpresa != null) {
   			return this.investidorEmpresa.getCnpj() + codigoAtivo + dataFormatada;
   		}
   		
   		return "";
   	}
}

