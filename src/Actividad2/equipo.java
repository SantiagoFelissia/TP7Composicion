/*
 *
Del jugador se sabe su nombre, edad, posición y efectividad (es un valor de tipo double que se asigna de
acuerdo de su desempeño y va de 0 a 10).
Un jugador no puede modificar su nombre pero si el resto de los atributos, Escribe el constructor
correspondiente.
El equipo tiene un nombre, un año de creación y una colección de jugadores. No se debe poder modificar ni el
nombre ni el año de creación del equipo (constructor).
Se debe poder agregar, y quitar jugadores, además el equipo puede informar la cantidad de jugadores, el
promedio de edad general del equipo, el promedio de los mayores de edad, el promedio de los menores de edad,
y la efectividad del equipo (es una sumatoria de la efectividad de todos los jugadores). Escribe además el
método toString de ambas clases.
 * 
 */
package Actividad2;
public class equipo{
private String nombre;
private int creacion;
private ArrayList<Jugador> jugadores= new ArrayList<Jugador>();

public Equipo(String nombre, int creacion) {
       super();
       this.nombre = nombre;
       this.creacion = creacion;
   }


   public String getNombre() {
       return nombre;
   }


   public int getCreacion() {
       return creacion;
   }


   public void agregarJugador (Jugador jugador)
{
   this.jugadores.add (jugador);
}
public void eliminarJugador (Jugador jugador)
{
this.jugadores.remove (jugador);
}

public int getCantidadJugadores () {
   return this.jugadores.size();
}

public double promedioEdad()
{
double suma=0;
double resultado=0;
for(int i=0; i<this.jugadores.size();i++) {
    Jugador e=this.jugadores.get(i);
    suma+=e.getEdad();
}
resultado=suma/this.jugadores.size();
return resultado;
}
public double efectividadCalificacion()
{
double suma=0;

for(int i=0; i<this.jugadores.size();i++) {
    Jugador n=this.jugadores.get(i);
    suma+=n.getCalificacion();
}

return suma;
}
public int Menores() {
int menores = 0;

for(int i = 0; i < this.jugadores.size(); i++) {
Jugador j = this.jugadores.get(i);

if(j.getEdad() < 18) {
menores++;
}
}

return menores;
}

public int Mayores() {
int mayores = 0;

for(int i = 0; i < this.jugadores.size(); i++) {
Jugador j = this.jugadores.get(i);

if(j.getEdad() > 18) {
mayores++;
}
}

return mayores;
}





   @Override
   public String toString() {
       return "Equipo [nombre=" + nombre + ", creacion=" + creacion + ", jugadores=" + jugadores + "]";
   }
}