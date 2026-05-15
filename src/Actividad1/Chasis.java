package Actividad1;

public class Chasis {
private String nChasis;
private double peso;
public String getnChasis() {
	return nChasis;
}
public double getPeso() {
	return peso;
}
@Override
public String toString() {
	return "Chasis [nChasis=" + nChasis + ", peso=" + peso + "]";
}
public Chasis(String nChasis, double peso) {
	super();
	this.nChasis = nChasis;
	this.peso = peso;
}


}
