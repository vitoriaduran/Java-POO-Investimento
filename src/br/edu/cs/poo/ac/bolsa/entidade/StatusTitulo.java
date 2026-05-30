package br.edu.cs.poo.ac.bolsa.entidade;

public enum StatusTitulo {
	ATIVO(1,"Titulo Ativo"),
	CANCELADO(2,"Titulo Cancelado"),
	VENCIDO(3,"Titulo Vencido");
	
	private final int codigo;
	private final String descricao;
	
	private StatusTitulo(int codigo, String descricao) {
		this.codigo	= codigo;
		this.descricao = descricao;
	}
	
	public int getCodigo() {
		return codigo;
	}
	public String getDescricao() {
		return descricao;
	}
	
}
