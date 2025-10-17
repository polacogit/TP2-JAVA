import java.time.LocalDate;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        Universidad uni = new Universidad();

        // Crear profesores
        Profesor prof1 = new Profesor("Ana", "García", 45, "P123", "Matemáticas", 20);
        Profesor prof2 = new Profesor("Luis", "Martínez", 38, "P456", "Informática", 12);

        // Crear materias
        Materia mat1 = new Materia("Álgebra", 8.5);
        Materia mat2 = new Materia("Programación", 9.0);
        Materia mat3 = new Materia("Cálculo", 7.0);

        // Asignar profesores a materias
        prof1.asignarMateria(mat1);
        prof2.asignarMateria(mat2);
        prof1.asignarMateria(mat3);

        // Crear estudiantes
        Estudiante e1 = new Estudiante("Carlos", "Alonso", 20, "E100", "Ingeniería");
        e1.agregarMateria(mat1);
        e1.agregarMateria(mat2);

        Estudiante e2 = new Estudiante("María", "Bermúdez", 22, "E101", "Ingeniería");
        e2.agregarMateria(mat2);
        e2.agregarMateria(mat3);

        Estudiante e3 = new Estudiante("Joaquín", "Cáceres", 21, "E102", "Licenciatura");
        e3.agregarMateria(mat1);
        e3.agregarMateria(mat3);

        // Crear personal no docente
        Personal p1 = new Personal(
                "Sofía", "Domínguez", 35, "PR200",
                "Administración", "Secretaria",
                LocalDate.of(2018, 3, 15)
        );

        // Agregar todos a la universidad
        uni.agregarMiembro(prof1);
        uni.agregarMiembro(prof2);
        uni.agregarMiembro(e1);
        uni.agregarMiembro(e2);
        uni.agregarMiembro(e3);
        uni.agregarMiembro(p1);

        // POLIMORFISMO 
        System.out.println("=== Miembros de la Universidad ===");
        for (MiembroUniversidad m : uni.listarMiembros()) {
            System.out.println(m.obtenerRol() + ": " + m.obtenerInformacionCompleta());
        }

        // contar estudiantes por carrera 
        Estudiante[] arregloEstudiantes = uni.obtenerEstudiantesComoArray();
        System.out.println("\nEstudiantes totales: " + arregloEstudiantes.length);
        System.out.println("Contar Ingeniería (recursivo): "
                + Universidad.contarEstudiantesRecursivo(arregloEstudiantes, "Ingeniería", 0));
        System.out.println("Contar Ingeniería (iterativo): "
                + Universidad.contarEstudiantesIterativo(arregloEstudiantes, "Ingeniería"));

        // --- RECURSIVIDAD: buscar estudiante por documento ---
        String dniBuscar = "E101";
        Estudiante encontradoR = Universidad.buscarEstudianteRecursivo(arregloEstudiantes, dniBuscar, 0);
        Estudiante encontradoI = Universidad.buscarEstudianteIterativo(arregloEstudiantes, dniBuscar);
        System.out.println("\nBuscar " + dniBuscar + " (recursivo): "
                + (encontradoR != null ? encontradoR.obtenerInformacionCompleta() : "no encontrado"));
        System.out.println("Buscar " + dniBuscar + " (iterativo): "
                + (encontradoI != null ? encontradoI.obtenerInformacionCompleta() : "no encontrado"));

        // --- PROMEDIO RECURSIVO ---
        Materia[] materiasE1 = e1.getMaterias().toArray(new Materia[0]);
        System.out.println("\nPromedio de e1 (iterativo): " + e1.calcularPromedioIterativo());
        System.out.println("Promedio de e1 (recursivo): " + Estudiante.calcularPromedioRecursivo(materiasE1, 0));

        // --- ORDENAMIENTO Y BÚSQUEDA BINARIA ---
        Universidad.ordenarEstudiantesPorApellido(arregloEstudiantes);
        System.out.println("\nEstudiantes ordenados por apellido:");
        Arrays.stream(arregloEstudiantes).forEach(s -> System.out.println(s.getApellido() + ", " + s.getNombre()));

        String apellidoBuscar = "Bermúdez";
        int idx = Universidad.busquedaBinariaEstudiantes(arregloEstudiantes, apellidoBuscar);
        System.out.println("\nBúsqueda binaria apellido '" + apellidoBuscar + "' → índice: "
                + idx + (idx >= 0
                ? ", encontrado: " + arregloEstudiantes[idx].obtenerInformacionCompleta()
                : " (no encontrado)"));
    }
}
