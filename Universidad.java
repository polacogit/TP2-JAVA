
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;


public class Universidad {
private List<MiembroUniversidad> miembros = new ArrayList<>();


public void agregarMiembro(MiembroUniversidad m) { miembros.add(m); }


public List<MiembroUniversidad> listarMiembros() { return miembros; }


public List<MiembroUniversidad> buscarPorRol(String rol) {
List<MiembroUniversidad> salida = new ArrayList<>();
for (MiembroUniversidad m : miembros) if (m.obtenerRol().equalsIgnoreCase(rol)) salida.add(m);
return salida;
}


// Convierte a array de Estudiante si es posible
public Estudiante[] obtenerEstudiantesComoArray() {
List<Estudiante> ests = new ArrayList<>();
for (MiembroUniversidad m : miembros) {
if (m instanceof Estudiante) ests.add((Estudiante) m);
}
return ests.toArray(new Estudiante[0]);
}


// Contar estudiantes recursivo
public static int contarEstudiantesRecursivo(Estudiante[] estudiantes, String carrera, int indice) {
if (estudiantes == null || indice >= estudiantes.length) return 0;
int suma = (estudiantes[indice].getCarrera().equalsIgnoreCase(carrera)) ? 1 : 0;
return suma + contarEstudiantesRecursivo(estudiantes, carrera, indice + 1);
}


// Iterativo equivalente
public static int contarEstudiantesIterativo(Estudiante[] estudiantes, String carrera) {
if (estudiantes == null) return 0;
int cont = 0;
for (Estudiante e : estudiantes) if (e.getCarrera().equalsIgnoreCase(carrera)) cont++;
return cont;
}


// Buscar estudiante recursivo por documento
public static Estudiante buscarEstudianteRecursivo(Estudiante[] estudiantes, String documento