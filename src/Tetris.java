/**
 * Clase de manejo del juego
 * @author Andres, Bryan, Valeria
 * @version 2.0 */
import java.util.Scanner;
public class Tetris {
    private Scanner input;
    private String[][] mapaJuego;
    private boolean vivo;
    

PantalladeJuego screen = new PantalladeJuego();
ComboColores combos = new ComboColores();

    public Tetris(){
        mapaJuego = new String[20][10];
        llenarMapaJuego();
        vivo=true;
        while(vivo){ 
            System.out.print("ciclo nuevo");//// quitar luego
            Pieza piz = new Pieza(mapaJuego);
            mapaJuego = piz.getPiezainMapa();  //version mapa ya con pieza
            screen.imprimirMapaJuego(mapaJuego);
            Movimientos mov = new Movimientos(piz,mapaJuego, screen);
            mapaJuego = mov.getPostmapa();
            screen.imprimirMapaJuego(mapaJuego);
            System.out.print("salio de movimientos");//// quitar luego
            //vivo = looseGame();
            piz = null;
            mov = null;

        }


        if (!vivo){
            System.out.print("LOSS");
        }

      
    }


   
   /**
    *  Limpia completamente el tablero de piezas
    */
    private void llenarMapaJuego(){
        for(int i=0; i<20; i++){
            for(int j=0; j<10; j++){
                mapaJuego[i][j]="-";
            }
        }
    }



























   


    //FALTA PROBAR
    /**
     * chequea si las piezas han tocado el limite superior
     * @return booleano de si toco techo de matriz
     */

    public boolean looseGame(){ /// que no pare al generar nueva pieza 
        boolean collusion = false;
        for (int i = 0; i < 10 ; i++){
            if (mapaJuego[0][i] != "-"){
                collusion = false;
            }
        }
        return collusion;  
    }

    




    /**
     * Chequea una linea entera especifica iniciando en la izquierda
     * @return booleano que te dice si esta full llena la linea
     * @error no funciona bien si no comienza en la izquierda maxima
     */
    public boolean chequeoLineaRomper(int y, int x){
        if ( mapaJuego[y+1][x] == null){
            return true;
           
        }else if ( mapaJuego [y+1][x] != null && mapaJuego [y+1][x] != "-"){
            return chequeoLineaRomper(y+1, x);
        }
        return false;
     }
    



  
/**
 * especificamente borra las lineas completas de las posiciones marcadas en una lista recibida
 * ex: [1,2] borra todos los espacios de las filas 1 y 2 de la matriz
 * @param lineas lista de posiciones x de lineas que se van a borrar
 */
    public void limpiarLineas(int[] lineas){ 
        for ( int x : lineas ){
            for (int i = 0; i < mapaJuego[x].length; i++){
                mapaJuego[x][i] = "-";
            }
        }
    }


     /**
      * Va elemento por elemento en una fila llena agregando el uso del color al arbol
      @param color color de ese elemento de linea en especifico
      */
    public void agregarUsoColoresLinea(int y, int x){
            String color = colorPedazo (y, x);
            combos.cambiarFrecuencia(color);
            
       if ( mapaJuego [y+1][x] != null && mapaJuego [y+1][x] != "-"){
             agregarUsoColoresLinea(y+1, x);
        }
     }

     /**
      * chequea color del pedazo y lo devuleve
      * @return color del pedazo en formato String
      */
    public String colorPedazo(int y, int x){
          String color = "";
        if (mapaJuego[y][x].contains(Extras.Amarillo)){
            color = "Amarillo";
        }else if  (mapaJuego[y][x].contains(Extras.Azul)){
            color = "Azul";
        }else if  (mapaJuego[y][x].contains(Extras.Morado)){
            color = "Morado";
        }else if  (mapaJuego[y][x].contains(Extras.Rojo)){
            color = "Rojo";
        }else if  (mapaJuego[y][x].contains(Extras.Verde)){
            color = "Verde";
        }
        return color;
    }

    /**
     * cuenta cantidad de cada color en una linea y dice cual es el mayor;
     * @param listaColores guarda la info numerica de cada uso de color
     * @param listaColoresNombres guarda los nombres de cada color y tiene relacion == posicion con listaColores
     * @return string con color dominante de esa linea
     */
    public String hallarColorDominante(int y, int x){
        int rojo = 0; int azul = 0; int amarillo = 0; int morado = 0; int verde = 0;
        int [] listaColores =  { amarillo, azul,  morado, rojo, verde};
        String[] listaColoresNombres = {"Amarillo", "Azul","Morado", "Rojo", "Verde"};
        int dominante = -1;
        for (int i = 0; i < 10; i++){ 
            String color = colorPedazo(y,i);
            if ( color == "Amarillo"){
                amarillo++;
            }else if (color == "Azul"){
                azul++;
            }else if ( color == "Morado"){
                morado++;
            }else if (color == "Rojo"){
                rojo++;
            }else if (color == "Verde"){
                verde++;
        }
        for (int j = 0; j < 5; j++){
            if (listaColores[j] >= dominante ){
                dominante = j;
            }
        }
       return listaColoresNombres[dominante];
    }








    //Chequeo vertical 4 colores
    int[] lineasporBorrar = new int[4];
    public void chequeo4Colores(String colorAnterior, int y, int x, int contador, int[] lineasporBorrar){
    }



    //resumen:
    //chequeoLineaRomper == true si linea esta llena
    //limpiarLineas == limpia todas las linea en una lista  de x recibida 
    //agregarUsoColoresLinea == va elemento por elemento en una linea sumando uso a cada color
    //colorPedazo == devuleve String color de linea
    //hallarColorDominante == da ese dato de una linea en especifico



    //public int calcularPuntos(String nombre){
    //inicio
    //combo = 1
    //rompe linea
    //agregar frecuencia a cada color
    //suma las frecuancias de los colores existemtes en esa fila   
    //chequea color dominante de cada linea abajo hacia arriba
    //get puntaje  (suma x combo)  //screen.actualizarPuntaje();


    //posterior
     //rompe linea
    //agregar frecuencia a cada color
    //suma las frecuancias de los colores existemtes en esa fila 
    //chequea color dominante de cada linea abajo hacia arriba
    //calcula dano:
    // si color dominante es igual al anteriro, combo ++1 
    // sino combo regresa = 1
    // suma x combo
    
    // suma total de todas las sumas y lo mete al puntaje 

}


    
   