/**
 * Clase de manejo del juego
 * @author Andres, Bryan, Valeria
 * @version 2.0 */
import java.util.Scanner;
public class Tetris {
    private Scanner input;
    private String[][] mapaJuego;
    private boolean vivo;

Pantalla screen = new Pantalla();
ComboColores combos = new ComboColores();

    public Tetris(){
        mapaJuego = new String[20][10];
        llenarMapaJuego();
        vivo=true;
        while(vivo){ 
            Pieza piz = new Pieza(mapaJuego);
            mapaJuego = piz.getPiezainMapa();  //version mapa ya con pieza
            screen.imprimirMapaJuego(mapaJuego);
            Movimientos mov = new Movimientos(piz,mapaJuego, screen);
            mapaJuego = mov.getPostmapa();
            System.out.print("cambio pieza");//// quitar luego
            vivo = looseGame();

        }


        if (!vivo){
            System.out.print("LOSS");
        }

        input.close();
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

    //Para Puntaje
    //referencia de como usar:
    //combo.calcularPuntos( nombre color )
    //screen.actualizarPuntaje();


    //Para Chequeos 
    
    /**
     * chequea si las piezas han tocado el limite superior
     * @return booleano de si toco techo de matriz
     */

    public boolean looseGame(){
        boolean collusion = false;
        for (int i = 0; i < mapaJuego[0].length ; i++){
            if (mapaJuego[0][i] != "-"){
                collusion = false;
            }
        }
        return collusion;  
    }

    


///a partir de abajo no se han agregado del todo aun 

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
     
    //funcion para bajar lineas arriba 
    //chequeo de 4 colores provoca combo y se borran las 4 filas 



}    
    
    
   