package com.ut4_POO;

import java.time.LocalDate;
import java.util.Arrays;

public class Pedido {
	private String codPedido = "";
	// lista de articulos (muchos articulos...)
	
	private String fecPedido = "";
	private float precioTotalPedido = 0.0f;
	private int numArtPedidos = 0;
	private float pesoPedido = 0.0f;
	private Persona persona;
	private Articulo articulo [] = new Articulo [5];
	
	// Añadir el producto
	public void anyadirArticulo (Articulo articulo) {
		if (articulo != null) {
		this.articulo [numArtPedidos] = articulo;
		numArtPedidos++;
		System.out.println("numArtPedido: " + numArtPedidos);
		}
	}
	
	public void borrarArticulo (int posicion) {
		// 1. Buscamos el artículo en el array por el código del artículo
		
		// 2. Si se encuentra, recogemos posición
		// 2.1 Encontrado, posición movemos desde esa posición hasta el final de los artículos
		
		// 3. Si no se encuentra devolver false
		
		// Primero comprobar si la posicion intoducida tiene articulo
		
				if (articulo [posicion] != null) {
					boolean continuar = true;
					
					while (continuar == true) {
						if (articulo[posicion+1] != null) {
							// Copiar articulo siguiente en la posición actual
							// Lo cual también borra el articulo a borrar
							
							articulo[posicion] = articulo[posicion+1];
							posicion++;
						} else {
							
							articulo[posicion] = null;
							continuar = false;
						}
					}
				} else {
					// Si el articulo que se quiere borrar ya es nulo
					System.out.println("Posición vacía");
				}		
	}

	
	/* calcular el precio total
	

	 */
	
	/* calcular el pesoPedido
	

	 */
		
	/* crear Pedido
	

	 */
		
	public boolean crearPedido () {
		boolean retorno = false;
		fecPedido = LocalDate.now().toString();
		System.out.println();
		return retorno;
	}
	
	public Pedido(String codPedido, Persona persona) {
		super();
		this.codPedido = codPedido;
		this.persona = persona;
	}

	public boolean cerrarPedido () {
		boolean retorno = false;
		
		return retorno;
	}
	
	public String getFechaPedido() {
		return fecPedido;
	}

	public void setFechaPedido(String fechaPedido) {
		this.fecPedido = fechaPedido;
	}

	public void setArticulo(Articulo[] articulo) {
		this.articulo = articulo;
		// Prevenir no machacar su existe
		
		numArtPedidos = numArtPedidos + articulo.length;
	}
	
	public void setArticulo(Articulo articulo) {
		this.articulo[numArtPedidos] = articulo;
		numArtPedidos++;
	}

	public float getPrecioTotalPedido() {
		return precioTotalPedido;
	}

	public void setPrecioTotalPedido(float precioTotalPedido) {
		this.precioTotalPedido = precioTotalPedido;
	}

	public int getNumArtPedidos() {
		return numArtPedidos;
	}

	public void setNumArtPedidos(int numArtPedidos) {
		this.numArtPedidos = numArtPedidos;
	}

	public float getPesoPedido() {
		return pesoPedido;
	}

	public void setPesoPedido(float pesoPedido) {
		this.pesoPedido = pesoPedido;
	}

	public String getCodPedido() {
		return codPedido;
	}
	
	@Override
	public String toString() {
		return "Pedido [codPedido=" + codPedido + ", fecPedido=" + fecPedido + ", precioTotalPedido="
				+ precioTotalPedido + ", numArtPedidos=" + numArtPedidos + ", pesoPedido=" + pesoPedido + ", persona="
				+ persona + ", articulo=" + Arrays.toString(articulo) + "]";
	}
}
