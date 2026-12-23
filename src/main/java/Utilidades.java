import java.util.Scanner;


public class Utilidades {
    public static String leerCadena(Scanner teclado, String s) {
        String texto;
        System.out.print(s);
        texto = teclado.nextLine();
        return texto;
    }

    public static int leerNumero(Scanner teclado, String mensaje, int minimo, int maximo) {
        int numero = 0;
        boolean valido = false;
        while(!valido){
            String texto = leerCadena(teclado,mensaje);
            try{
                int candidato = Integer.parseInt(texto);
                if(candidato<=maximo && candidato>= minimo){
                    numero = candidato;
                    valido = true;
                }

            }catch (NumberFormatException e){
            }
        }
        return numero;
    }

    public static int leerDiaDeLaSemana(Scanner teclado, String mensaje) {
        int posicion = -1;
        while(posicion == -1){
            posicion = diaSemanaAPosicion(leerCadena(teclado,mensaje));
        }
        return posicion;
    }

    public static int diaSemanaAPosicion(String dia) {
        int resultado = -1;
        if(dia != null && dia.length() == 1){
            char letra = Character.toUpperCase(dia.charAt(0));
            switch (letra) {
                case 'L':
                    resultado = 0;
                    break;
                case 'M':
                    resultado = 1;
                    break;
                case 'X':
                    resultado = 2;
                    break;
                case 'J':
                    resultado = 3;
                    break;
                case 'V':
                    resultado = 4;
                    break;
                case 'S':
                    resultado = 5;
                    break;
                case 'D':
                    resultado = 6;
                    break;
            }
        }
        return resultado;
    }

    public static String posicionADiaSemana(int pos) {
        String[] dias = {
                "Lunes", "Martes", "Miércoles", "Jueves", "Viernes", "Sábado", "Domingo"
        };
        String resultado = "Desconocido";
        if(pos>= 0 && pos < dias.length){
            resultado = dias[pos];
        }
        return resultado;
    }
}