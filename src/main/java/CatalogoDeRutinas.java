import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class CatalogoDeRutinas {

    private Rutina[] rutinas;
    private int numRutinas;
    public CatalogoDeRutinas(int maxRutinasEnCatalogo) {
        rutinas = new Rutina[maxRutinasEnCatalogo];
        numRutinas = 0;
    }

    public boolean agregarRutina(Rutina rutina) {
        boolean seAgrega = false;
        if(rutina != null){
            if(catalogoCompleto()){
                System.out.println("No se pueden añadir más rutinas.");
            }else{
                rutinas[numRutinas] = rutina;
                numRutinas++;
                seAgrega = true;
            }
        }
        return seAgrega;
    }

    public Rutina[] buscarRutinaPorNombre(String texto) {
        int contador = 0;
        String filtro = (texto == null) ? "" : texto.toLowerCase();

        for(int i = 0; i < numRutinas; i++){

            if(coincideNombre(rutinas[i], filtro)){
                contador++;
            }
        }
        Rutina[] resultados = new Rutina[contador];
        int idx = 0;

        for(int i = 0; i < numRutinas; i++){
            if(coincideNombre(rutinas[i], filtro)){
                resultados[idx] = rutinas[i];
                idx++;
            }
        }
        return resultados;
    }
    private boolean coincideNombre(Rutina rutina, String filtro){
        return rutina != null && rutina.getNombre().toLowerCase().contains(filtro);
    }

    public void guardarRutinasEnArchivo(String nombreArchivo) throws IOException {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < numRutinas; i++) {
            sb.append(rutinas[i].toRawString());
        }
        Files.writeString(Path.of(nombreArchivo), sb.toString(), StandardCharsets.UTF_8);
    }

    public void cargarRutinasDeArchivo(String nombreArchivo, int maxEjercicios, int maxEstiramientos) throws IOException {
        List<String> lineas = Files.readAllLines(Path.of(nombreArchivo), StandardCharsets.UTF_8);
        String nombreRutina = null;
        boolean leyendoEstiramientos = false;
        List<String> ejercicios = new ArrayList<>();
        List<String> estiramientos = new ArrayList<>();

        for (String linea : lineas) {
            if ("=====".equals(linea)) {
                if (nombreRutina != null && !catalogoCompleto()) {
                    Rutina rutina = new Rutina(nombreRutina, maxEjercicios, maxEstiramientos);
                    for (String ej : ejercicios) {
                        rutina.agregarEjercicio(ej);
                    }
                    for (String est : estiramientos) {
                        rutina.agregarEstiramiento(est);
                    }
                    agregarRutina(rutina);
                }
                nombreRutina = null;
                leyendoEstiramientos = false;
                ejercicios.clear();
                estiramientos.clear();
            } else if ("ESTIRAMIENTOS".equals(linea)) {
                leyendoEstiramientos = true;
            } else if (nombreRutina == null) {
                nombreRutina = linea;
            } else if (leyendoEstiramientos) {
                estiramientos.add(linea);
            } else {
                ejercicios.add(linea);
            }
        }
    }

    public boolean catalogoCompleto() {
        return numRutinas >= rutinas.length;
    }

    public int numRutinas() {
        return numRutinas;
    }

    public void eliminarRutina(Rutina seleccionada) {
        int indice = -1;
        for(int i = 0; i < numRutinas; i++){
            if(indice == -1 && rutinas[i] == seleccionada){
                indice = i;
            }
        }
        if(indice != -1){
            for(int j = indice; j < numRutinas - 1; j++){
                rutinas[j] = rutinas[j + 1];
            }
            numRutinas--;
            rutinas[numRutinas] = null;
        }
    }
}
