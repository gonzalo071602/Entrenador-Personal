import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

public class PlanificadorSemanal {

    private int DIAS_SEMANA = 7;
    private Rutina[] plan;

    public PlanificadorSemanal() {
        this.plan = new Rutina[DIAS_SEMANA];
    }

    public void agregarEntrenamiento(int dia, Rutina rutina) {
        if(dia < DIAS_SEMANA && dia >= 0){
            plan[dia] = rutina;
        }
    }

    private String celda(String texto, int ancho) {
        int relleno = ancho - texto.length();
        return " " + texto + " ".repeat(relleno);
    }
    @Override
    public String toString() {
        int maxLongitud = 9;
        int anchoColumna = maxLongitud + 1;
        for(int i = 0; i < DIAS_SEMANA; i++){
            if(plan[i] != null){
                if(plan[i].getNombre().length() > maxLongitud){
                    maxLongitud = plan[i].getNombre().length();
                }
            }
        }anchoColumna = maxLongitud + 1;

        String[] dias = {"Lunes", "Martes", "Miércoles", "Jueves", "Viernes", "Sábado", "Domingo"};
        String separador = "-".repeat(DIAS_SEMANA * (anchoColumna + 1));
        StringBuilder sb = new StringBuilder();

        sb.append(separador).append("\n");
        for(int i = 0; i < DIAS_SEMANA; i++){
            sb.append(celda(dias[i], anchoColumna));
        }
        sb.append("\n").append(separador).append("\n");

        for(int i = 0; i < DIAS_SEMANA; i++){
            String nombre = (plan[i] == null) ? "" : plan[i].getNombre();
            sb.append(celda(nombre,anchoColumna));
        }
        sb.append("\n").append(separador).append("\n\n");

        return sb.toString();
    }

    public void guardarPlanEnArchivo(String nombreArchivo) throws IOException {
        String[] dias = {"Lunes", "Martes", "Miércoles", "Jueves", "Viernes", "Sábado", "Domingo"};
        StringBuilder sb = new StringBuilder();

        for(int i = 0; i < DIAS_SEMANA; i++){
            String rutinaTexto = (plan[i] == null) ? "Descanso" : plan[i].getNombre();
            sb.append(dias[i]).append(": ").append(rutinaTexto).append("\n");
        }
        Files.writeString(Path.of(nombreArchivo), sb.toString(), StandardCharsets.UTF_8);
    }
}
