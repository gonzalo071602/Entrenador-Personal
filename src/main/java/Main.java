public class Main {
    public static void main(String[] args) {

        if(args.length != 3 && args.length != 4){
            System.out.println("Uso: java Main <maxEjercicios> <maxEstiramientos> <maxRutinas> [archivo]");
            return;
        }
        int maxEjercicios;
        int maxEstiramientos;
        int maxRutinas;
        try {
            maxEjercicios = Integer.parseInt(args[0]);
            maxEstiramientos = Integer.parseInt(args[1]);
            maxRutinas = Integer.parseInt(args[2]);
        } catch (NumberFormatException e) {
            System.out.println("Uso: java Main <maxEjercicios> <maxEstiramientos> <maxRutinas> [archivo]");
            return;
        }
        if (maxEjercicios < 0 || maxEstiramientos < 0 || maxRutinas < 0) {
            System.out.println("Uso: java Main <maxEjercicios> <maxEstiramientos> <maxRutinas> [archivo]");
            return;
        }

        InterfazUsuario interfaz;
        if(args.length == 3){
            interfaz = new InterfazUsuario(maxEjercicios, maxEstiramientos, maxRutinas);
        }else{
            interfaz = new InterfazUsuario(maxEjercicios,maxEstiramientos,maxRutinas,args[3]);
        }
        interfaz.iniciar();
    }
}