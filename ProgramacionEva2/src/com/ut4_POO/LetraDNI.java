package com.ut4_POO;


public class LetraDNI {
		
	private final String letras = "TRWAGMYFPDXBNJZSQVHLCKE";
	private String letraDni = "";
	
	public boolean calculoLetraDNI (String dni) {
		boolean retorno = false;
		
		retorno = this.trocearDni(dni);
		
		return retorno;
	}
	
	private boolean trocearDni(String dni) {
		boolean retorno = false;
		String numDNI = "";
		String letraDNI = "";
		
		numDNI = dni.substring(0,dni.length()-1);
		
		letraDNI = dni.substring(dni.length()-1, dni.length()).toUpperCase();
		this.letraDni = letraDNI;
		
		if (isNumeric (letraDNI)) {
			System.out.println("La operación no HDST es posible ya que no tenemos una letra");
		}
		else {
			retorno = this.resultadoOperacion(numDNI,  letraDNI);
			System.out.println("La operación ");
		}
		return retorno;
	}
	
	@Override
	public String toString() {
		return ", letraDni=" + letraDni;
	}

	private boolean resultadoOperacion (String numDNI, String letraDNI) {
		boolean retorno = false;
		Character letra;
		int posicion = -1;
		
		posicion = (Integer.parseInt(numDNI) % 23);
		
		letra = letras.charAt(posicion);
		
		if (letraDNI.charAt(0) == letra.charValue()) {
			retorno = true;
		}
		else 
			System.out.println("Las letras NOoooooo son iguales");
		
		return retorno;
	}
	
	private static boolean isNumeric(String str) {
	    try {
	        Integer.parseInt(str);
	        return true; 
	    } catch (NumberFormatException nfe) {
	        return false;
	    }
	    
	}	
}