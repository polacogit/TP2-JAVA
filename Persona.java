
    import java.util.Objects;


public class Persona {
private String nombre;
private String apellido;
private int edad;
private String documento; // atributo único


public Persona(String nombre, String apellido, int edad, String documento) {
this.nombre = nombre;
this.apellido = apellido;
this.edad = edad;
this.documento = documento;
}


// Getters y setters
public String getNombre() { return nombre; }
public void setNombre(String nombre) { this.nombre = nombre; }


public String getApellido() { return apellido; }
public void setApellido(String apellido) { this.apellido = apellido; }


public int getEdad() { return edad; }
public void setEdad(int edad) { this.edad = edad; }


public String getDocumento() { return documento; }
public void setDocumento(String documento) { this.documento = documento; }


@Override
public String toString() {
return String.format("%s %s, %d años, DNI: %s", nombre, apellido, edad, documento);
}


@Override
public boolean equals(Object o) {
if (this == o) return true;
if (!(o instanceof Persona)) return false;
Persona persona = (Persona) o;
return Objects.equals(documento, persona.documento);
}


@Override
public int hashCode() {
return Objects.hash(documento);
}
}

