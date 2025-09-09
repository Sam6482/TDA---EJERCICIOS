import java.util.ArrayList;
import java.util.List;

public class App extends alumno {
    public static void main(String[] args) throws Exception {
        
        List <alumno> alumnos = new ArrayList<>();
        alumno a1 = new alumno();

        a1.setid(1);
        a1.setNombre("Samuel");
        a1.setPromedio(89);

        alumno a2 = new alumno();

        a2.setid(2);
        a2.setNombre("max");
        a2.setPromedio(80);

        alumno a3 = new alumno();

        a3.setid(3);
        a3.setNombre("Diego Ali");
        a3.setPromedio(70);

        alumno a4 = new alumno();

        a4.setid(4);
        a4.setNombre("Angelica");
        a4.setPromedio(90);

        alumno a5 = new alumno();

        a5.setid(5);
        a5.setNombre("Sylvanna");
        a5.setPromedio(80);

        alumno a6 = new alumno();

        a6.setid(6);
        a6.setNombre("Jorge");
        a6.setPromedio(50);

        alumnos.add(a1);
        alumnos.add(a2);
        alumnos.add(a3);
        alumnos.add(a4);
        alumnos.add(a5);
        alumnos.add(a6);

        double CalcularPromedio = 0;

        for (alumno Alumno : alumnos) {
            CalcularPromedio += Alumno.getPromedio();
            
        }

        double promedioFinal = CalcularPromedio / alumnos.size();
        System.out.println("Promedio inicial" + promedioFinal);

        alumnos.removeIf(alumno -> alumno.getPromedio() < 60);
        
        System.out.println("\nistas despues de eliminar a no aprobados");
        for (alumno alumno : alumnos) {
            System.out.println(alumno);
        }

    }
}
