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



























    //screen.actualizarPuntaje();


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
    public boolean chequeoLinea(int y, int x){
        if ( mapaJuego[y+1][x] == null){
            return true;
           
        }else if ( mapaJuego [y+1][x] != null && mapaJuego [y+1][x] != "-"){
            return chequeoLinea(y+1, x);
        }
        return false;
     }
    
  
/**
 * especificamente borra las lineas completas de las posiciones marcadas en una lista recibida
 * ex: [1,2] borra todos los espacios de las filas 1 y 2 de la matriz
 */
    public void limpiezaLineas(int[] lineas){ 
        for ( int x : lineas ){
            for (int i = 0; i < mapaJuego[x].length; i++){
                mapaJuego[x][i] = "-";
            }
        }
    }
    // falta hacer version que devuelva color dominante en vez de booleano
     







    //Funcion para verificar si hay 4 colores seguidos
    //if (mapaJuego[y][x].contains(Extras.Amarillo){
        //combo.calcularPuntos( "Amarillo" );
    //} )
     //pieza vecina es igual al color que revise hasta que sea 4 veces solo forma vertical






    //public int calcularPuntos(String nombre){
    //inicio
    //combo = 1
    //rompe linea
    //agregar frecuencia a cada color
    //suma las frecuancias de los colores existemtes en esa fila 
    //chequea color dominante de cada linea abajo hacia arriba
    //get puntaje  (suma x combo)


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


    
   