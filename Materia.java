
    public class Materia {
private String nombre;
private double nota; // nota que tiene el estudiante en esta materia
private Profesor profesor; // referencia al profesor que la dicta


public Materia(String nombre, double nota) {
this.nombre = nombre;
this.nota = nota;
}


public String getNombre() { return nombre; }
public void setNombre(String nombre) { this.nombre = nombre; }


public double getNota() { return nota; }
public void setNota(double nota) { this.nota = nota; }


public Profesor getProfesor() { return profesor; }
public void setProfesor(Profesor profesor) { this.profesor = profesor; }


@Override
public String toString() {
String prof = (profesor != null) ? profesor.getNombre() + " " + profesor.getApellido() : "(sin profesor)";
return String.format("Materia: %s, nota: %.2f, profesor: %s", nombre, nota, prof);
}
}
}
