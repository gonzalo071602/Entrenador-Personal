import java.util.Arrays;

public class Rutina {

    private String nombre;
    private int ejerciciosAct, estiramientosAct;
    private String[] ejercicios , estiramientos;

    public Rutina(String nombre, int maxEjercicios, int maxEstiramientos) {

        this.nombre = nombre;
        this.ejerciciosAct = 0;
        this.estiramientosAct = 0;
        this.ejercicios = new String[maxEjercicios];
        this.estiramientos = new String[maxEstiramientos];
    }

    public String getNombre() {
        return nombre;
    }

    public String[] getEjercicios() {
        return Arrays.copyOf(ejercicios,ejerciciosAct);
    }

    public String[] getEstiramientos() {
        return Arrays.copyOf(estiramientos,estiramientosAct);
    }

    public boolean agregarEjercicio(String ejercicio) {
        boolean anadido = false;
        if(ejerciciosCompletos()){
            System.out.println("No se pueden añadir más ejercicios.");
        }else{
            ejercicios[ejerciciosAct] = ejercicio;
            ejerciciosAct++;
            anadido = true;
        }
        return anadido;
    }

    public boolean agregarEstiramiento(String estiramiento) {
        boolean anadido = false;
        if(estiramientosCompletos()){
            System.out.println("No se pueden añadir más estiramientos.");
        }else{
            estiramientos[estiramientosAct] = estiramiento;
            estiramientosAct++;
            anadido = true;
        }
        return anadido;
    }

    public boolean ejerciciosCompletos() {
        boolean completo = false;
        if(ejerciciosAct >= getMaxEjercicios()){
            completo = true;
        }
        return completo;
    }

    public boolean estiramientosCompletos() {
        boolean completo = false;
        if(estiramientosAct >= getMaxEstiramientos()){
            completo = true;
        }
        return completo;
    }

    public int numEjercicios() {
        return ejerciciosAct;
    }

    public int numEstiramientos() {
        return estiramientosAct;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Rutina: ").append(nombre).append("\n");
        sb.append("Ejercicios:\n");
        for(int i = 0;i < ejerciciosAct; i++){
            sb.append("- ").append(ejercicios[i]).append("\n");
        }
        sb.append("Estiramientos:\n");
        for(int i = 0; i < estiramientosAct; i++){
            sb.append(i + 1).append(". ").append(estiramientos[i]).append("\n");
        }
        return sb.toString();
    }

    public String toRawString() {
        StringBuilder sb = new StringBuilder();
        sb.append(nombre).append("\n");
        for(int i = 0; i < ejerciciosAct; i++){
            sb.append(ejercicios[i]).append("\n");
        }
        sb.append("ESTIRAMIENTOS\n");
        for(int i = 0; i < estiramientosAct; i++){
            sb.append(estiramientos[i]).append("\n");
        }
        sb.append("=====\n");
        return sb.toString();
    }

    public int getMaxEjercicios() {
        return ejercicios.length;
    }

    public int getMaxEstiramientos() {
        return estiramientos.length;
    }
}