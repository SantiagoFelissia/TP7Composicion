package Actividad1;

public class prueba {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Motor m1=new Motor("M123", 20, "GASOLERO");
		Chasis ch1=new Chasis("Ch_123", 1200);
		Automovil a = new Automovil("Renault", 19, m1, ch1, 10000000);
		System.out.println(a.toString());
	}

}
