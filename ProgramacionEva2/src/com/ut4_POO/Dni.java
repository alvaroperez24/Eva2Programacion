package com.ut4_POO;

import java.util.Scanner;

public class Dni {
	String dni = "";
	LetraDNI letraDni = new LetraDNI ();
	
	public String getDni () {
		return dni;
	}
	
	public String setDni (String dni) {
		return dni;
	}
	
	public String getLetraDNI () {
		return getLetraDNI();
	}
	
	public String setLetraDNI (LetraDNI letraDNI) {
		this.letraDni = letraDNI;
		return dni;
	}
		
	@Override
	public String toString() {
		return dni + letraDni;
	}

	public boolean dniAdd () {
		boolean retorno = false;
		String dni = "12345678z";
		Scanner sc = new Scanner (System.in);
		
		retorno = letraDni.calculoLetraDNI(dni);
		if (retorno == false) {
			System.out.println("No se puede añadir el DNI por ser incorrecto");
		} else
			this.dni = dni;
		
		sc.close();
		return retorno;
	}
	
	public boolean dniAdd (String dni) {
		boolean retorno = false;
		
		retorno = letraDni.calculoLetraDNI(dni);
		if (retorno == false) {
			System.out.println("No se puede añadir el DNI por ser incorrectooooo");
		} else {
			this.dni = dni;
		}
		
		return retorno;
	}	
}
