public class Alumno {

    // Atributos
    String nombre;
    double[] calificaciones = new double[5];

    // Método para calcular promedio
    public double calcularPromedio(double[] calificaciones) {

        double suma = 0;

        for (int i = 0; i < calificaciones.length; i++) {
            suma = suma + calificaciones[i];
        }

        return suma / calificaciones.length;
    }

    // Método para obtener la calificación final
    public char obtenerCalificacion(double promedio) {

        if (promedio <= 50) {
            return 'F';
        } else if (promedio <= 60) {
            return 'E';
        } else if (promedio <= 70) {
            return 'D';
        } else if (promedio <= 80) {
            return 'C';
        } else if (promedio <= 90) {
            return 'B';
        } else {
            return 'A';
        }
    }

    // Método para imprimir resultados
    public void imprimirResultados(String nombre, double promedio, char calificacion) {

        System.out.println("Nombre del estudiante: " + nombre);

        for (int i = 0; i < calificaciones.length; i++) {
            System.out.println("Calificación " + (i + 1) + ": " + calificaciones[i]);
        }

        System.out.println("Promedio: " + promedio);
        System.out.println("Calificación: " + calificacion);
    }

    // Método principal
    public static void main(String[] args) {

        Alumno alumno = new Alumno();

        // Nombre del alumno
        alumno.nombre = "Carlos";

        // Calificaciones
        alumno.calificaciones[0] = 95;
        alumno.calificaciones[1] = 88;
        alumno.calificaciones[2] = 90;
        alumno.calificaciones[3] = 85;
        alumno.calificaciones[4] = 92;

        // Calcular promedio
        double promedio = alumno.calcularPromedio(alumno.calificaciones);

        // Obtener letra
        char calificacion = alumno.obtenerCalificacion(promedio);

        // Mostrar resultados
        alumno.imprimirResultados(alumno.nombre, promedio, calificacion);
    }
}