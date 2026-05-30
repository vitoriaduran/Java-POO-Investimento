package br.edu.cs.poo.ac.bolsa.entidade;

import java.time.LocalDate;
import java.time.Period;
import java.io.Serializable;
import java.math.BigDecimal;

public class Investidor implements Serializable {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private String nome;
	private Endereco endereco;
	private LocalDate dataCriacao;
	private BigDecimal bonus = BigDecimal.ZERO;
	private Contatos contatos;
	
	public Investidor() {
		
	}
	public Investidor(String nome, Endereco endereco, LocalDate dataCriacao, BigDecimal bonus, Contatos contatos ) {
		this.nome = nome; 
		this.endereco = endereco; 
		this.dataCriacao = dataCriacao;
		this.bonus = bonus;
		this.contatos = contatos; 
	}
	
	public String getNome() {
		return nome;
	}
	public Endereco getEndereco() {
		return endereco;
	}
	public Contatos getContatos() {
		return contatos;
	}
	
	public void setNome(String nome) {
		this.nome = nome;
	}
	public void setEndereco(Endereco endereco) {
		this.endereco = endereco;
	}
	public void setContatos(Contatos contatos) {
		this.contatos = contatos;
	}
	
	protected LocalDate getDataCriacao() {
		return dataCriacao;
	}
	protected void setDataCriacao(LocalDate dataCriacao) {
		this.dataCriacao = dataCriacao;
	}
	
	public BigDecimal getBonus() {
		return bonus;
	}
	
	public int getIdade() {
		LocalDate hoje = LocalDate.now();
		return Period.between(this.dataCriacao, hoje).getYears();
	}
	
	public void creditarBonus(BigDecimal valor) {
		if (valor != null) {
			this.bonus = this.bonus.add(valor);		
		}
			
	}
	public void debitarBonus(BigDecimal valor) {
		if (valor !=null) {
			this.bonus = this.bonus.subtract(valor);
		}
	}
}
