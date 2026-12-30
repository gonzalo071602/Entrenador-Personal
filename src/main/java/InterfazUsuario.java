import java.io.IOException;
import java.util.Scanner;

public class InterfazUsuario {
    private CatalogoDeRutinas catalogo;
    private PlanificadorSemanal planificador;
    private int maxEjercicios;
    private int maxEstiramientos;

    private static final String[] NOMBRES_DIAS = {
            "Lunes", "Martes", "Miércoles", "Jueves", "Viernes", "Sábado", "Domingo"
    };

    public InterfazUsuario(int maxEjercicios, int maxEstiramientos, int maxRutinasEnCatalogo) {
        this.maxEjercicios  = maxEjercicios;
        this.maxEstiramientos = maxEstiramientos;
        catalogo = new CatalogoDeRutinas(maxRutinasEnCatalogo);
        planificador = new PlanificadorSemanal();
    }

    public InterfazUsuario(int maxEjercicios, int maxEstiramientos, int maxRutinasEnCatalogo, String archivoRutinas) {
        this(maxEjercicios, maxEstiramientos, maxRutinasEnCatalogo);
        try{
            catalogo.cargarRutinasDeArchivo(archivoRutinas, maxEjercicios, maxEstiramientos);
        } catch (IOException e) {
            System.out.println("Error al cargar el archivo.");
        }
    }

    public void iniciar() {
        Scanner scanner = new Scanner(System.in);
        menuPrincipal(scanner);
        scanner.close();
    }

    private int leerEnteroEnRango(Scanner scanner, String prompt, int min, int max){
        int valor = min - 1;
        boolean valido = false;

        while(!valido){
            System.out.print(prompt);
            String entrada = scanner.nextLine().trim();
            try{
                valor = Integer.parseInt(entrada);
                if(valor >= min && valor <= max){
                    valido = true;
                }
            } catch (NumberFormatException e) {
                valido = false;
            }
        }return valor;
    }

    private void menuPrincipal(Scanner scanner) {
        int opcion = 0;
        while(opcion != 7){
            System.out.println("--- Menú Principal ---");
            System.out.println("1. Agregar Rutina");
            System.out.println("2. Consultar/Editar Rutina");
            System.out.println("3. Planificar Entrenamientos");
            System.out.println("4. Guardar Rutinas");
            System.out.println("5. Cargar Rutinas");
            System.out.println("6. Guardar Plan Semanal");
            System.out.println("7. Salir");
            System.out.println();

            opcion = leerEnteroEnRango(scanner, "Elige una opción: ", 1, 7);

            if(opcion == 1){
                agregarRutina(scanner);
            }else if(opcion == 2){
                consultarRutina(scanner);
            }else if(opcion == 3){
                planificarEntrenamientos(scanner);
            }else if(opcion == 4){
                guardarRutinas(scanner);
            }else if(opcion == 5){
                cargarRutinas(scanner);
            }else if(opcion == 6){
                guardarPlanSemanal(scanner);
            }
        }
    }

    private void agregarRutina(Scanner scanner) {
        String nombre;
        System.out.print("Nombre de la rutina: ");
        nombre = scanner.nextLine();
        Rutina rutina = new Rutina(nombre, maxEjercicios, maxEstiramientos);

        System.out.print("Introduce los ejercicios (una línea por ejercicio, escribe 'fin' para terminar):");
        String ej = scanner.nextLine();
        while(!"fin".equalsIgnoreCase(ej)){
            rutina.agregarEjercicio(ej);
            ej = scanner.nextLine();
        }

        System.out.print("Introduce los estiramientos (una línea por estiramiento, escribe 'fin' para terminar):");
        String est = scanner.nextLine();
        while(!"fin".equalsIgnoreCase(est)){
            rutina.agregarEstiramiento(est);
            est = scanner.nextLine();
        }
        if(catalogo.agregarRutina(rutina)){
            System.out.println("¡Rutina agregada exitosamente!");
        }else{
            System.out.println("No se pudo añadir la rutina.");
        }
    }

    private void consultarRutina(Scanner scanner) {
        Rutina rutina = buscarRutinaPorNombre(scanner);
        if(rutina != null){
            editarRutina(scanner, rutina);
        }
    }

    private Rutina buscarRutinaPorNombre(Scanner scanner) {
        Rutina resultado = null;
        boolean terminado = false;

        while(!terminado){
            System.out.print("Introduce el texto de la rutina a buscar (-FIN- para volver): ");
            String texto = scanner.nextLine();

            if("-FIN-".equals(texto)){
                terminado = true;
            }else{
                Rutina[] encontradas = catalogo.buscarRutinaPorNombre(texto);
                if(encontradas.length == 0){
                    System.out.print("No se encontraron rutinas.");
                }else{
                    resultado = seleccionarRutina(scanner, encontradas);
                    terminado = true;
                }
            }
        }
        return resultado;
    }

    private void editarRutina(Scanner scanner, Rutina seleccionada) {
        boolean seguirEditando = true;
        while(seguirEditando){
            System.out.print(seleccionada.toString());
            System.out.println("1. Añadir ejercicio");
            System.out.println("2. Añadir estiramiento");
            System.out.println("3. Eliminar rutina");
            System.out.println("4. Volver");

            int opcion = leerEnteroEnRango(scanner, "Elige una opción: ", 1, 4);

            if(opcion == 1){
                System.out.print("Introduce el ejercicio a añadir: ");
                seleccionada.agregarEjercicio(scanner.nextLine());
                seguirEditando  = false;
            }else if(opcion == 2){
                System.out.print("Introduce el estiramiento a añadir: ");
                seleccionada.agregarEstiramiento(scanner.nextLine());
                seguirEditando = false;
            }else if(opcion == 3){
                catalogo.eliminarRutina(seleccionada);
                System.out.print("Rutina eliminada.");
                seguirEditando = false;
            }else{
                seguirEditando = false;
            }
        }
    }

    private Rutina seleccionarRutina(Scanner scanner, Rutina[] rutinas) {
        System.out.println("Rutinas encontradas:");
        for(int i = 0; i < rutinas.length; i++){
            System.out.println((i + 1) + ". " + rutinas[i].getNombre());
        }
        int elegida = leerEnteroEnRango(scanner, "Elige una rutina: ", 1, rutinas.length);
        return rutinas[elegida - 1];
    }

    private int codigoDiaAIndice(String entrada){
        String codigo = entrada.trim().toUpperCase();
        int indice = -1;

        if ("L".equals(codigo)) {
            indice = 0;
        } else if ("M".equals(codigo)) {
            indice = 1;
        } else if ("X".equals(codigo)) {
            indice = 2;
        } else if ("J".equals(codigo)) {
            indice = 3;
        } else if ("V".equals(codigo)) {
            indice = 4;
        } else if ("S".equals(codigo)) {
            indice = 5;
        } else if ("D".equals(codigo)) {
            indice = 6;
        }

        return indice;
    }

    private void planificarEntrenamientos(Scanner scanner) {
        System.out.println("Planificación de entrenamientos para la semana:");
        System.out.println(planificador.toString());

        int dia = -1;
        while(dia == -1){
            System.out.print("Introduce el día de la semana (L, M, X, J, V, S, D): ");
            dia = codigoDiaAIndice(scanner.nextLine());
        }
        Rutina seleccionada = buscarRutinaPorNombre(scanner);
        if(seleccionada != null){
            planificador.agregarEntrenamiento(dia, seleccionada);
            System.out.println("Rutina planificada para " + NOMBRES_DIAS[dia] + ".");
        }
    }

    private void guardarRutinas(Scanner scanner) {
        System.out.print("Introduce el nombre del archivo donde guardar las rutinas: ");
        String archivo = scanner.nextLine();
        try{
            catalogo.guardarRutinasEnArchivo(archivo);
            System.out.println("Rutinas guardadas en " + archivo);
        } catch (IOException e) {
            System.out.println("Error al guardar el archivo.");
        }
    }

    private void cargarRutinas(Scanner scanner) {
        System.out.print("Introduce la ruta del archivo de donde cargar las rutinas: ");
        String archivo = scanner.nextLine();
        try{
            catalogo.cargarRutinasDeArchivo(archivo, maxEjercicios, maxEstiramientos);
            System.out.println("Rutinas cargadas desde " + archivo);
        }catch(IOException e){
            System.out.println("Error al cargar el archivo.");
        }
    }

    private void guardarPlanSemanal(Scanner scanner) {
        System.out.print("Introduce el nombre del archivo donde guardar el plan semanal: ");
        String archivo = scanner.nextLine();
        try{
            planificador.guardarPlanEnArchivo(archivo);
            System.out.println("Plan semanal guardado en " + archivo);
        } catch (IOException e) {
            System.out.println("Error al guardar el archivo.");
        }
    }
}