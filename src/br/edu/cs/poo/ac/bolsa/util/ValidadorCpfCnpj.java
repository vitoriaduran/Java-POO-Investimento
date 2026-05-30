package br.edu.cs.poo.ac.bolsa.util;

public class ValidadorCpfCnpj {
	public static ResultadoValidacao validarCpf(String cpf) {
		if (cpf == null || cpf.isEmpty()) {
			return ResultadoValidacao.NAO_INFORMADO;
		}
		String apenasNumeros = cpf.replaceAll("[^0-9]", "");
		
		if(apenasNumeros.length() != 11 || apenasNumeros.matches("(\\d)\\1{10}")) {
			return ResultadoValidacao.FORMATO_INVALIDO;
		}
		int soma = 0;
	    int peso = 10;
	    for (int i = 0; i < 9; i++) {
	        soma += Character.getNumericValue(apenasNumeros.charAt(i)) * peso;
	        peso--;
	    }
	    int resto = 11 - (soma % 11);
	    int dv1Calculado = (resto > 9) ? 0 : resto;

	    soma = 0;
	    peso = 11;
	    for (int i = 0; i < 10; i++) {
	        soma += Character.getNumericValue(apenasNumeros.charAt(i)) * peso;
	        peso--;
	    }
	    resto = 11 - (soma % 11);
	    int dv2Calculado = (resto > 9) ? 0 : resto;

	    int dv1Digitado = Character.getNumericValue(apenasNumeros.charAt(9));
	    int dv2Digitado = Character.getNumericValue(apenasNumeros.charAt(10));

	    if (dv1Calculado != dv1Digitado || dv2Calculado != dv2Digitado) {
	        return ResultadoValidacao.DV_INVALIDO;
	    }
	    return null; 

	}
	
	public static ResultadoValidacao validarCnpj(String cnpj) {
		if(cnpj == null || cnpj.isEmpty()) {
			return ResultadoValidacao.NAO_INFORMADO;
		}
		
		String apenasNumero = cnpj.replaceAll("[^0-9]", "");
		if(apenasNumero.length() != 14 || apenasNumero.matches("(\\d)\\1{13}")) {
			return ResultadoValidacao.FORMATO_INVALIDO;
		}
		
		int[] pesosDV1 = {5, 4, 3, 2, 9, 8, 7, 6, 5, 4, 3, 2};
	    int[] pesosDV2 = {6, 5, 4, 3, 2, 9, 8, 7, 6, 5, 4, 3, 2};

	    int soma = 0;
	    for (int i = 0; i < 12; i++) {
	        soma += Character.getNumericValue(apenasNumero.charAt(i)) * pesosDV1[i];
	    }
	    int resto = soma % 11;
	    int dv1Calculado = (resto < 2) ? 0 : 11 - resto;

	    soma = 0;
	    for (int i = 0; i < 13; i++) {
	        soma += Character.getNumericValue(apenasNumero.charAt(i)) * pesosDV2[i];
	    }
	    resto = soma % 11;
	    int dv2Calculado = (resto < 2) ? 0 : 11 - resto;

	    int dv1Digitado = Character.getNumericValue(apenasNumero.charAt(12));
	    int dv2Digitado = Character.getNumericValue(apenasNumero.charAt(13));

	    if (dv1Calculado != dv1Digitado || dv2Calculado != dv2Digitado) {
	        return ResultadoValidacao.DV_INVALIDO;
	    }

	    return null;
		
	}

}
