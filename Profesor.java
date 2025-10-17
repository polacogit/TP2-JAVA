import java.util.ArrayList;
import java.util.List;


public class Profesor extends Persona implements MiembroUniversidad {
private String especialidad;
private int añosExperiencia;
private List<Materia> materiasAsignadas = new ArrayList<>();


public Profesor(String nombre, String apellido, int edad, String documento,
String especialidad, int añosExperiencia) {
super(nombre, apellido, edad, documento);
this.especialidad = especialidad;
this.añosExperiencia = añosExperiencia;
}


public String getEspecialidad() { return especialidad; }
public void setEspecialidad(String especialidad) { this.especialidad = especialidad; }


public int getAñosExperiencia() { return añosExperiencia; }
public void setAñosExperiencia(int añosExperiencia) { this.añosExperiencia = añosExperiencia; }


public List<Materia> getMateriasAsignadas() { return materiasAsignadas; }
public void setMateriasAsignadas(List<Materia> materiasAsignadas) { this.materiasAsignadas = materiasAsignadas; }


public void asignarMateria(Materia materia) {
if (materia == null) return;
materiasAsignadas.add(materia);
materia.setProfesor(this);
}


@Override
public String obtenerRol() { return "Profesor"; }


@Override
public String obtenerInformacionCompleta() {
return String.format("%s | Especialidad: %s | Años exp: %d | Materias a cargo: %d",
super.toString(), especialidad, añosExperiencia, materiasAsignadas.size());
}


@Override
public String toString() {
return String.format("Profesor: %s, especialidad: %s, años: %d", super.toString(), especialidad, añosExperiencia);
}
}