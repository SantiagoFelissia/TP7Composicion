package Actividad2;


public class Jugador {
	private String nombre;
	private int edad;
	private String posicion; 
	private double calificacion;
	
	public int getEdad() {
		return edad;
	}
	public void setEdad(int edad) {
		this.edad = edad;
	}
	public String getPosicion() {
		return posicion;
	}
	public void setPosicion(String posicion) {
		this.posicion = posicion;
	}
	public double getCalificacion() {
		return calificacion;
	}
	public void setCalificacion(double calificacion) {
		this.calificacion = calificacion;
	}
	public String getNombre() {
		return nombre;
	}
	@Override
	public String toString() {
		return "Jugador [nombre=" + nombre + ", edad=" + edad + ", posicion=" + posicion + ", calificacion="
				+ calificacion + "]";
	}
	public Jugador(String nombre, int edad, String posicion, double calificacion) {
		super();
		this.nombre = nombre;
		this.edad = edad;
		this.posicion = posicion;
		this.calificacion = calificacion;
	}
	
	
	
}