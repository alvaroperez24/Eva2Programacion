package com.ut4_POO;

public class Profesor extends Trabajador {
	private String departamento;
		

	public Profesor(String dni, String name, String apell1, String apell2, String fecNac, int nrp,
			Parentesco parentesco, String departamento) {
		super(dni, name, apell1, apell2, fecNac, nrp, parentesco);
		this.departamento = departamento;
	}

	public Profesor(String dni, int nrp) {
		super(dni, nrp);
		// TODO Auto-generated constructor stub
	}
	
	public Profesor(String dni, String name, String apell1, String apell2, String fecNac, int nrp,
			Parentesco parentesco) {
		super(dni, name, apell1, apell2, fecNac, nrp, parentesco);
		// TODO Auto-generated constructor stub
	}
	
	public String getDepartamento() {
		return departamento;
	}

	public void setDepartamento(String departamento) {
		this.departamento = departamento;
	}
	
	
	@Override
	public String toString() {
		return "\n" +  super.toString() + ", Profesor departamento: " + departamento;
	}
	
	public void recorrerDatos () {
		System.out.println("Profesor " + super.getName() + " primer apellido " + super.getApell1() + " segundo apellido " + super.getApell2());
	}
}
