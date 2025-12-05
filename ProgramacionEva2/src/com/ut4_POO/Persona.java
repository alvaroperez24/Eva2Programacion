package com.ut4_POO;

import java.util.Objects;
import java.time.*;

public class Persona {
	
	private Dni dni = new Dni ();
	protected String name;
	private String apell1;
	private String apell2;
	private String fecNac;
	private LocalDate localDate;
	private Parentesco parentesco;
	private Pedido pedido;
	
	private int diaNac = 0;
	private int mesNac = 0;
	private int anyoNac = 0;
	
	@Override
	public int hashCode() {
		return Objects.hash(apell1, apell2, dni, fecNac, name);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj) {
			System.out.println("Entro comparación de objetos:");
			return true;
	}
		
		if (obj == null) {
				System.out.println("Entro en obj null:");
				return false;
		}
			
		if (getClass() != obj.getClass()) {
			System.out.println("Entro por comparación de clases:");
			return false;
		}
		
		System.out.println("Comparo las propiedades de los 2 objetos");
		Persona other = (Persona) obj;
		return Objects.equals(apell1, other.apell1) && Objects.equals(apell2, other.apell2)
				&& Objects.equals(dni, other.dni) && Objects.equals(fecNac, other.fecNac)
				&& Objects.equals(name, other.name);
	}
	
	public Persona(String dni, String name, String apell1, String apell2, String fecNac,Parentesco parentesco) {
		//super();
		System.out.println("Entro en creacion de persona");
		if (this.dni.dniAdd(dni)== true) {	
			System.out.println("DNI es correcto, creamos a la persona");
			this.name = name;
			this.apell1 = apell1;
			this.apell2 = apell2;
			this.fecNac = fecNac;
			this.parentesco = parentesco;
			this.localDate = LocalDate.now();
			this.fecNac = "" + LocalDate.now().getDayOfMonth() + "/" + LocalDate.now().getMonth().getValue() + "/" + LocalDate.now().getDayOfYear();
			
			System.out.println ("Fecha actual: " + this.fecNac);
			//System.out.println ("Hora actual: " + LocalTime.now());
			
			System.out.println ("Fecha actual: " + this.diaNac + "/" + this.mesNac + "/" + this.anyoNac);
			
			} else {
			System.out.println("DNI incorrecto");
			}
	}
	
	public String getDni() {
		return getDni();
	}
	public void setDni(String name) {
		this.dni = dni;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getApell1() {
		return apell1;
	}

	public void setApell1(String apell1) {
		this.apell1 = apell1;
	}

	public String getApell2() {
		return apell2;
	}

	public void setApell2(String apell2) {
		this.apell2 = apell2;
	}

	public String getFecNac() {
		return fecNac;
	}
	
	public void setFecNac(String fecNac) {
		this.fecNac = fecNac;
	}

	public Persona (String dni) {
		if (this.dni.dniAdd(dni)== true) {	
			System.out.println("DNI es correcto, creamos a la persona");
			this.name = "";
			this.apell1 = "";
			this.apell2 = "";
			this.fecNac = "";
		} else {
			System.out.println("DNI incorrecto");
		}
	}

	@Override
	public String toString() {
				return " [dni=" + dni + ","
				+ " name="+ name + ","
				+ " apell1=" + apell1 + ","
				+ " apell2=" + apell2 + ","
				+ " fecNac=" + fecNac + ","
				+ " parentesco=" + parentesco + "]";
	}
	
	public void realizarPedido () {
		System.out.println("Entro a realizar pedido");
		//this.pedido = new Pedido ();
		this.pedido.crearPedido();
		
	}
}

