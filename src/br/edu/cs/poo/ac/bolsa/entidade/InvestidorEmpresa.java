package br.edu.cs.poo.ac.bolsa.entidade;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.io.Serializable;

public class InvestidorEmpresa extends Investidor implements Serializable{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private String cnpj; 
	private double faturamento; 
	
	public InvestidorEmpresa() {
		super();
	}
    
	public InvestidorEmpresa(String nome, Endereco endereco, LocalDate dataAbertura, BigDecimal bonus, Contatos contatos,
			String cnpj, double faturamento) {
		super(nome, endereco, dataAbertura,bonus, contatos );
		this.cnpj = cnpj;
		this.faturamento = faturamento;
		this.setDataCriacao(dataAbertura);
	}
	
	public String getCnpj() {
		return cnpj;
	}
	public double getFaturamento() {
		return faturamento;
	}
	public void setCnpj(String cnpj) {
		this.cnpj = cnpj;
	}
	public void setFaturamento(double faturamento) {
		this.faturamento = faturamento;
	}
	
	
	public LocalDate getDataAbertura() {
		return this.getDataCriacao();	
	}
	 public void setDataAbertura(LocalDate dataAbertura) {
		 this.setDataCriacao(dataAbertura);
	 }
}
