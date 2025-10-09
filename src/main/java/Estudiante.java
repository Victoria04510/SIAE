import java.util.ArrayList;
import java.util.List;

public class Estudiante {
    private String rut;
    private String nombre;
    private String password;
    private List<String> asignaturasInscritas;

    public Estudiante(String rut, String nombre, String password, List<String> asignaturasInscritas) {
        this.rut = rut;
        this.nombre = nombre;
        this.password = password;
        this.asignaturasInscritas = asignaturasInscritas != null ? asignaturasInscritas : new ArrayList<>();
    }

    public String getRut() {
        return rut;
    }

    public String getNombre() {
        return nombre;
    }

    public String getPassword() {
        return password;
    }

    public List<String> getAsignaturasInscritas() {
        return asignaturasInscritas;
    }

    public void agregarAsignaturaInscrita(String codigoAsignatura) {
        this.asignaturasInscritas.add(codigoAsignatura);
    }

    @Override
    public String toString() {
        return "Estudiante{" +
                "rut='" + rut + '\'' +
                ", nombre='" + nombre + '\'' +
                ", asignaturasInscritas=" + asignaturasInscritas +
                '}';
    }
}