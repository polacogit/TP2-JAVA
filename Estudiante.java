import java.util.ArrayList;

public class Estudiante extends Persona implements MiembroUniversidad {
private String carrera;
private double promedio; // campo cache opcional
private List<Materia> materias = new ArrayList<>();


public Estudiante(String nombre, String apellido, int edad, String documento,
String carrera) {
super(nombre, apellido, edad, documento);
this.carrera = carrera;
}


// Getters y setters
public String getCarrera() { return carrera; }
public void setCarrera(String carrera) { this.carrera = carrera; }
public double getPromedio() {
// actualizar promedio con la versión iterativa
this.promedio = calcularPromedioIterativo();
return promedio;
}


public List<Materia> getMaterias() { return materias; }
public void setMaterias(List<Materia> materias) { this.materias = materias; }


public void agregarMateria(Materia m) { this.materias.add(m); }


// Versión iterativa
public double calcularPromedioIterativo() {
if (materias == null || materias.isEmpty()) return 0.0;
double suma = 0.0;
for (Materia m : materias) suma += m.getNota();
return suma / materias.size();
}


// Versión recursiva (según la firma pedida)
public static double calcularPromedioRecursivo(Materia[] materias, int indice) {
if (materias == null || materias.length == 0) return 0.0;
int n = materias.length;
if (indice >= n) return 0.0; // caso base: no hay elementos desde indice -> 0


// Si estamos en el último elemento, su "promedio" desde acá es su nota
if (indice == n - 1) return materias[indice].getNota();


// promedio del subarray [indice+1 .. n-1]
double avgResto = calcularPromedioRecursivo(materias, indice + 1);
int elementosResto = n - (indice + 1);


// Convertir avgResto a sumaResto para poder combinar
double sumaResto = avgResto * elementosResto;
double sumaTotal = materias[indice].getNota() + sumaResto;
int elementosTotales = n - indice;
return sumaTotal / elementosTotales;
}


@Override
public String obtenerRol() {
return "Estudiante";
}


@Override
public String obtenerInformacionCompleta() {
return String.format("%s | Carrera: %s | Promedio: %.2f", super.toString(), carrera, getPromedio());
}


@Override
public String toString() {
return String.format("Estudiante: %s, carrera: %s, promedio: %.2f", super.toString(), carrera, getPromedio());
}
}